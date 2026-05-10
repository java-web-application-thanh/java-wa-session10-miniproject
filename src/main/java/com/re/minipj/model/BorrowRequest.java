package com.re.minipj.model;

import com.re.minipj.validation.ValidBorrowDates;
import com.re.minipj.validation.ValidItemAvailability;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@ValidBorrowDates
@ValidItemAvailability
public class BorrowRequest {
    private Long itemId;

    @NotBlank(message = "{studentName.required}")
    @Size(max = 80, message = "{studentName.size}")
    private String studentName;

    @NotBlank(message = "{studentCode.required}")
    @Pattern(regexp = "^[A-Za-z]{2}\\d{4,10}$", message = "{studentCode.pattern}")
    private String studentCode;

    @NotBlank(message = "{email.required}")
    @Email(message = "{email.invalid}")
    private String email;

    @NotNull(message = "{quantity.required}")
    @Min(value = 1, message = "{quantity.min}")
    private Integer quantity = 1;

    @NotNull(message = "{receiveDate.required}")
    @Future(message = "{receiveDate.future}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate receiveDate;

    @NotNull(message = "{returnDate.required}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate returnDate;

    @NotBlank(message = "{reason.required}")
    @Size(min = 10, max = 500, message = "{reason.size}")
    private String reason;

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(LocalDate receiveDate) {
        this.receiveDate = receiveDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
