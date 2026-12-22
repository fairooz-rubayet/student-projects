#!/usr/bin/env python3
"""expense-split, shared-expense splitting with minimal settlements.

Money is integer cents. Expenses split equally among participants; leftover
cents from indivisible amounts go to the first participants deterministically.
Balances net to zero, and settle() computes a greedy minimal transfer list.

Usage (demo CLI):
    python expense_split.py
Stdlib only.
"""
import json


class Splitter:
    def __init__(self):
        self.expenses = []          # dicts: payer, cents, participants, label
        self._balances = {}         # name -> net cents (+ means owed money)

    def _touch(self, name):
        self._balances.setdefault(name, 0)

    def add_expense(self, payer, amount_cents, participants, label=""):
        if amount_cents <= 0:
            raise ValueError("amount must be positive")
        if not participants:
            raise ValueError("at least one participant required")
        if len(set(participants)) != len(participants):
            raise ValueError("duplicate participants")
        n = len(participants)
        base, extra = divmod(amount_cents, n)
        self._touch(payer)
        self._balances[payer] += amount_cents
        for i, p in enumerate(participants):
            self._touch(p)
            share = base + (1 if i < extra else 0)
            self._balances[p] -= share
        self.expenses.append({"payer": payer, "cents": amount_cents,
                              "participants": list(participants), "label": label})

    def balances(self):
        return dict(self._balances)

    def settle(self):
        """Greedy minimal transfers [(from, to, cents)] that zero everyone."""
        debtors = sorted(((-v, k) for k, v in self._balances.items() if v < 0))
        creditors = sorted(((v, k) for k, v in self._balances.items() if v > 0), reverse=True)
        transfers = []
        di = ci = 0
        debt = [[name, amt] for amt, name in debtors]
        cred = [[name, amt] for amt, name in creditors]
        while di < len(debt) and ci < len(cred):
            pay = min(debt[di][1], cred[ci][1])
            if pay > 0:
                transfers.append((debt[di][0], cred[ci][0], pay))
            debt[di][1] -= pay
            cred[ci][1] -= pay
            if debt[di][1] == 0:
                di += 1
            if cred[ci][1] == 0:
                ci += 1
        return transfers


def main():
    s = Splitter()
    s.add_expense("alice", 3000, ["alice", "bob", "carol"], "dinner")
    s.add_expense("bob", 1200, ["alice", "bob"], "taxi")
    s.add_expense("carol", 999, ["alice", "bob", "carol"], "tickets")
    print("balances (cents):", s.balances())
    print("settlements:")
    for frm, to, cents in s.settle():
        print(f"  {frm} -> {to}: {cents} cents")


if __name__ == "__main__":
    main()
