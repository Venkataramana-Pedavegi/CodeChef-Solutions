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