package com.example.Bai4.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.example.Bai4.model.*;
@Service
public class CategoryService {
    private List<Category> listCategory = new ArrayList<>();

    public CategoryService() {
        // Khởi tạo một số dữ liệu mẫu để hiển thị lên Form
        listCategory.add(new Category(1, "Điện thoại"));
        listCategory.add(new Category(2, "Máy tính bảng"));
        listCategory.add(new Category(3, "Laptop"));
    }

    // Lấy toàn bộ danh sách danh mục
    public List<Category> getAll() {
        return listCategory;
    }

    // Tìm danh mục theo ID
    public Category get(int id) {
        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}