package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.entity.BorrowingTransaction;
import com.library.management.entity.User;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowingTransactionRepository;
import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowingService {

    private final BorrowingTransactionRepository transactionRepository;

    private final BookRepository bookRepository;

    private final UserRepository userRepository;

    @Transactional
    public BorrowingTransaction borrowBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        // Create transaction
        BorrowingTransaction transaction = BorrowingTransaction.builder()
                .user(user)
                .book(book)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusWeeks(2)) // Default 2 weeks
                .status("BORROWED")
                .build();

        // Update book copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return transactionRepository.save(transaction);
    }

    @Transactional
    public BorrowingTransaction returnBook(Long transactionId) {
        BorrowingTransaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if ("RETURNED".equals(transaction.getStatus())) {
            throw new RuntimeException("Book already returned");
        }

        transaction.setReturnDate(LocalDate.now());
        transaction.setStatus("RETURNED");

        Book book = transaction.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return transactionRepository.save(transaction);
    }

    public List<BorrowingTransaction> getTransactionsByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return transactionRepository.findByUser(user);
    }

    public List<BorrowingTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
