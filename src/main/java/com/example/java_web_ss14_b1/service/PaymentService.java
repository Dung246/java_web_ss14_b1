package com.example.java_web_ss14_b1.service;

import com.example.java_web_ss14_b1.entity.Order;
import com.example.java_web_ss14_b1.entity.Wallet;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final SessionFactory sessionFactory;

    public PaymentService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void processPayment(Long orderId, Long walletId, double totalAmount) {

        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // lấy dữ liệu
            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Không tìm thấy order");
            }

            Wallet wallet = session.get(Wallet.class, walletId);
            if (wallet == null) {
                throw new RuntimeException("Không tìm thấy wallet");
            }

            // kiểm tra tiền
            if (wallet.getBalance() < totalAmount) {
                throw new RuntimeException("Không đủ tiền trong ví");
            }

            // cập nhật
            order.setStatus("PAID");
            wallet.setBalance(wallet.getBalance() - totalAmount);

            // lưu
            session.update(order);
            session.update(wallet);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }

            throw new RuntimeException("Thanh toán thất bại: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}