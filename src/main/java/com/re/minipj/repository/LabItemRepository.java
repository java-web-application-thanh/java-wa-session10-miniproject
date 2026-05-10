package com.re.minipj.repository;

import com.re.minipj.model.ItemType;
import com.re.minipj.model.LabItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LabItemRepository {
    private final List<LabItem> items = new ArrayList<>();

    public LabItemRepository() {
        items.add(new LabItem(1L, "Màn hình Dell 24 inch", ItemType.DEVICE, "/assets/img-monitor.svg", 8, "Kho A"));
        items.add(new LabItem(2L, "Cáp chuyển HDMI - USB-C", ItemType.DEVICE, "/assets/img-cable.svg", 15, "Kho A"));
        items.add(new LabItem(3L, "Board Arduino Uno R3", ItemType.DEVICE, "/assets/img-board.svg", 12, "Kho B"));
        items.add(new LabItem(4L, "Phòng Lab IoT 301", ItemType.LAB, "/assets/img-lab.svg", 1, "Tầng 3"));
        items.add(new LabItem(5L, "Phòng Lab Network 402", ItemType.LAB, "/assets/img-lab.svg", 1, "Tầng 4"));
    }

    public List<LabItem> findAll() {
        return List.copyOf(items);
    }

    public Optional<LabItem> findById(Long id) {
        return items.stream().filter(item -> item.getId().equals(id)).findFirst();
    }
}
