package com.example.Kiemtragiuaky_5353.controller;

import com.example.Kiemtragiuaky_5353.entity.Course;
import com.example.Kiemtragiuaky_5353.repository.CategoryRepository;
import com.example.Kiemtragiuaky_5353.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/admin/courses")
public class AdminController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * QUAN TRỌNG: Đường dẫn này trỏ thẳng vào thư mục vật lý 'src' trong project.
     * Kết hợp với WebConfig, ảnh sẽ hiển thị ngay mà không cần Restart.
     */
    private static final String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/src/main/resources/static/images/";

    // 1. Hiển thị danh sách quản lý
    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "admin/course-list";
    }

    // 2. Form thêm mới
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/add-course";
    }

    // 3. Xử lý lưu mới kèm Upload ảnh
    @PostMapping("/add")
    public String save(@ModelAttribute Course course, @RequestParam("imageFile") MultipartFile imageFile) throws IOException {
        handleImageUpload(course, imageFile);
        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    // 4. Form cập nhật
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid course Id:" + id));
        model.addAttribute("course", course);
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/edit-course";
    }

    // 5. Xử lý cập nhật kèm Upload ảnh
    @PostMapping("/edit")
    public String update(@ModelAttribute Course course, @RequestParam("imageFile") MultipartFile imageFile) throws IOException {
        Course existingCourse = courseRepository.findById(course.getId()).orElseThrow();

        if (!imageFile.isEmpty()) {
            handleImageUpload(course, imageFile);
        } else {
            // Nếu không chọn ảnh mới, giữ lại đường dẫn ảnh cũ từ DB
            course.setImage(existingCourse.getImage());
        }

        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    // 6. Xóa học phần
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin/courses";
    }

    /**
     * Hàm phụ trợ xử lý lưu file ảnh vào thư mục vật lý
     */
    private void handleImageUpload(Course course, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            // Đảm bảo thư mục tồn tại
            Path uploadPath = Paths.get(UPLOAD_DIRECTORY);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Tạo tên file duy nhất (UUID)
            String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);

            // Lưu file
            Files.write(filePath, imageFile.getBytes());

            // Lưu đường dẫn ảo vào database (Khớp với mapping trong WebConfig)
            course.setImage("/images/" + fileName);
        }
    }
}