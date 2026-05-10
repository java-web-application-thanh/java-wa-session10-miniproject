package com.re.minipj.repository;

import com.re.minipj.model.BorrowRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BorrowRequestRepository {
    private final List<BorrowRequest> requests = new ArrayList<>();

    public List<BorrowRequest> findAll() {
        return List.copyOf(requests);
    }

    public void save(BorrowRequest request) {
        requests.add(request);
    }
}
