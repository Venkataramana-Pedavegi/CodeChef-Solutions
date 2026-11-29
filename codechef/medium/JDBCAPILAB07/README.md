# JDBCAPILAB07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Bank Transfer - Lab Problem

A banking application transfers money between accounts and awards reward points to the receiving account.

The `accounts` table stores:

```
id
balance
reward_points

```

`reward_points` must remain between `0` and `100`.

Complete the `transferWithReward()` method in `TransferService.java`.

Your method must:

- Use Connection.TRANSACTION_SERIALIZABLE as the transaction isolation level.
- Disable auto-commit before starting the transaction.
- Transfer the requested amount from the source account to the destination account.
- Roll back the entire transaction if: the source account does not have enough balance, or the destination account does not exist.
- Create a Savepoint immediately after the money transfer succeeds.
- Add the specified reward points to the destination account.
- If the reward update fails, roll back only to the savepoint and commit the money transfer.
- If the reward update succeeds, release the savepoint and commit the complete transaction.
- Restore auto-commit before returning.
- Do not close the Connection received by the method.
- Return: TRANSFER_AND_REWARD_COMMITTED when both operations succeed.
- Return: TRANSFER_COMMITTED_REWARD_ROLLED_BACK when the money transfer succeeds but the reward update is rolled back.
- Return: TRANSFER_FAILED when the money transfer cannot be completed.

 **Note: First run the program, then click on submit.**

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:01:47.257Z  

```cpp
                con.releaseSavepoint(savepoint);
                con.commit();

                return TransferResult.TRANSFER_AND_REWARD_COMMITTED;

            } catch (SQLException e) {
                con.rollback(savepoint);
                con.commit();

                return TransferResult.TRANSFER_COMMITTED_REWARD_ROLLED_BACK;
            }

        } catch (SQLException e) {
            if (!con.getAutoCommit()) {
                con.rollback();
            }
            throw e;

        } finally {
            if (!con.isClosed() && !con.getAutoCommit()) {
                con.setAutoCommit(true);
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB07)