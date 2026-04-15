package ra.edu.bai2.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class EmployeeDto {
    @Min(value = 18, message = "Tuổi phải lớn hơn 18")
    @Max(value = 60, message = "Tuổi phải nhỏ hơn 60")
    private int age;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    public EmployeeDto() {}

    public EmployeeDto(int age, String email) {
        this.age = age;
        this.email = email;
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}