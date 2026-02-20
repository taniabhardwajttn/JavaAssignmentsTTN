package com.ttn.bootcamp.jpa_assignment.service;

import com.ttn.bootcamp.jpa_assignment.entity.inheritance.singletable.CardPaymentST;
import com.ttn.bootcamp.jpa_assignment.entity.inheritance.singletable.ChequePaymentST;
import com.ttn.bootcamp.jpa_assignment.entity.inheritance.joined.CardPaymentJ;
import com.ttn.bootcamp.jpa_assignment.entity.inheritance.joined.ChequePaymentJ;
import com.ttn.bootcamp.jpa_assignment.entity.inheritance.tableperclass.CardPaymentTPC;
import com.ttn.bootcamp.jpa_assignment.entity.inheritance.tableperclass.ChequePaymentTPC;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Q3DataService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void insertQ3Data() {

        //single table
        CardPaymentST stCard = new CardPaymentST();
        stCard.setAmount(1000.0);
        stCard.setCardNumber("4111-1111-1111-1111");
        em.persist(stCard);

        ChequePaymentST stCheque = new ChequePaymentST();
        stCheque.setAmount(2000.0);
        stCheque.setChequeNumber("ST-CHQ-001");
        em.persist(stCheque);

        //joined
        CardPaymentJ jCard = new CardPaymentJ();
        jCard.setAmount(1500.0);
        jCard.setCardNumber("5222-2222-2222-2222");
        em.persist(jCard);

        ChequePaymentJ jCheque = new ChequePaymentJ();
        jCheque.setAmount(2500.0);
        jCheque.setChequeNumber("J-CHQ-001");
        em.persist(jCheque);

        //table per class
        CardPaymentTPC tpcCard = new CardPaymentTPC();
        tpcCard.setAmount(3000.0);
        tpcCard.setCardNumber("6333-3333-3333-3333");
        em.persist(tpcCard);

        ChequePaymentTPC tpcCheque = new ChequePaymentTPC();
        tpcCheque.setAmount(3500.0);
        tpcCheque.setChequeNumber("TPC-CHQ-001");
        em.persist(tpcCheque);

        System.out.println("Q3: Payment inheritance demo data inserted successfully.");
    }
}
