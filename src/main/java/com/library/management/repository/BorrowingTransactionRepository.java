package com.library.management.repository;

import com.library.management.entity.BorrowingTransaction;
import com.library.management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BorrowingTransactionRepository extends JpaRepository<BorrowingTransaction, Long> {
    List<BorrowingTransaction> findByUser(User user);

    List<BorrowingTransaction> findByStatus(String status);

    List<BorrowingTransaction> findByUserAndStatus(User user, String status);
}
