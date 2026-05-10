package com.re.minipj.service;

import com.re.minipj.model.BorrowRequest;
import com.re.minipj.model.LabItem;
import com.re.minipj.repository.BorrowRequestRepository;
import com.re.minipj.repository.LabItemRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LabPortalService {
    private final LabItemRepository itemRepository;
    private final BorrowRequestRepository requestRepository;

    public LabPortalService(LabItemRepository itemRepository, BorrowRequestRepository requestRepository) {
        this.itemRepository = itemRepository;
        this.requestRepository = requestRepository;
    }

    public List<LabItem> findItems() {
        return itemRepository.findAll();
    }

    public Optional<LabItem> findItem(Long itemId) {
        return itemRepository.findById(itemId);
    }

    public List<BorrowRequest> findRequests() {
        return requestRepository.findAll();
    }

    public void createRequest(BorrowRequest request) {
        requestRepository.save(copyOf(request));
    }

    public boolean isQuantityAvailable(Long itemId, Integer quantity) {
        if (itemId == null || quantity == null) {
            return true;
        }
        return itemRepository.findById(itemId)
                .map(item -> quantity <= item.getAvailableQuantity())
                .orElse(false);
    }

    public boolean hasLabCollision(Long itemId, LocalDate receiveDate, LocalDate returnDate) {
        if (itemId == null || receiveDate == null || returnDate == null) {
            return false;
        }
        return itemRepository.findById(itemId)
                .filter(LabItem::isLab)
                .map(item -> requestRepository.findAll().stream()
                        .filter(request -> itemId.equals(request.getItemId()))
                        .anyMatch(request -> overlaps(receiveDate, returnDate, request.getReceiveDate(), request.getReturnDate())))
                .orElse(false);
    }

    private boolean overlaps(LocalDate start, LocalDate end, LocalDate existingStart, LocalDate existingEnd) {
        return !start.isAfter(existingEnd) && !end.isBefore(existingStart);
    }

    private BorrowRequest copyOf(BorrowRequest source) {
        BorrowRequest target = new BorrowRequest();
        target.setItemId(source.getItemId());
        target.setStudentName(source.getStudentName());
        target.setStudentCode(source.getStudentCode());
        target.setEmail(source.getEmail());
        target.setQuantity(source.getQuantity());
        target.setReceiveDate(source.getReceiveDate());
        target.setReturnDate(source.getReturnDate());
        target.setReason(source.getReason());
        return target;
    }
}
