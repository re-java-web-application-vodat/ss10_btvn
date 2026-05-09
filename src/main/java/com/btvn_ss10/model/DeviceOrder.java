package com.btvn_ss10.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class DeviceOrder {
    @NotBlank(message = "Họ tên không được để trống")
    private String studentName;

    @Pattern(regexp = "^[A-Z]{2}\\d+$", message = "Mã SV phải bắt đầu bằng 2 chữ cái và theo sau là số (VD: HE123)")
    private String studentId;

    @Email(message = "Email không đúng định dạng")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @Min(value = 1, message = "Số lượng phải ít nhất là 1")
    private int quantity;

    @NotNull(message = "Vui lòng chọn ngày nhận")
    @Future(message = "Ngày nhận phải ở tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate borrowDate;

    @NotNull(message = "Vui lòng chọn ngày trả")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate returnDate;

    @NotBlank(message = "Vui lòng nhập lý do")
    private String reason;

    public @NotBlank(message = "Họ tên không được để trống") String getStudentName() {
        return studentName;
    }

    public void setStudentName(@NotBlank(message = "Họ tên không được để trống") String studentName) {
        this.studentName = studentName;
    }

    public @Pattern(regexp = "^[A-Z]{2}\\d+$", message = "Mã SV phải bắt đầu bằng 2 chữ cái và theo sau là số (VD: HE123)") String getStudentId() {
        return studentId;
    }

    public void setStudentId(@Pattern(regexp = "^[A-Z]{2}\\d+$", message = "Mã SV phải bắt đầu bằng 2 chữ cái và theo sau là số (VD: HE123)") String studentId) {
        this.studentId = studentId;
    }

    public @Email(message = "Email không đúng định dạng") @NotBlank(message = "Email không được để trống") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Email không đúng định dạng") @NotBlank(message = "Email không được để trống") String email) {
        this.email = email;
    }

    public @Min(value = 1, message = "Số lượng phải ít nhất là 1") int getQuantity() {
        return quantity;
    }

    public void setQuantity(@Min(value = 1, message = "Số lượng phải ít nhất là 1") int quantity) {
        this.quantity = quantity;
    }

    public @NotNull(message = "Vui lòng chọn ngày nhận") @Future(message = "Ngày nhận phải ở tương lai") LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(@NotNull(message = "Vui lòng chọn ngày nhận") @Future(message = "Ngày nhận phải ở tương lai") LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public @NotNull(message = "Vui lòng chọn ngày trả") LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(@NotNull(message = "Vui lòng chọn ngày trả") LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public @NotBlank(message = "Vui lòng nhập lý do") String getReason() {
        return reason;
    }

    public void setReason(@NotBlank(message = "Vui lòng nhập lý do") String reason) {
        this.reason = reason;
    }
}
