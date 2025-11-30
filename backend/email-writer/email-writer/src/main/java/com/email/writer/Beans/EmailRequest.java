package com.email.writer.Beans;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
