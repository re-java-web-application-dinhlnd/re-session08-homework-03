package com.re.bai3.dto;

import com.re.bai3.validator.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.NumberFormat;

public class WithdrawDto {
    @NotNull(message = "Bạn chưa nhập số tiền cần rút")
    @Min(value = 50000, message = "Số tiền rút tối thiểu từ 50.000 VNĐ")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public WithdrawDto() {
    }

    public WithdrawDto(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
