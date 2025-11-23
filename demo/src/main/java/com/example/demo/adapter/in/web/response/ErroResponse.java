package com.example.demo.adapter.in.web.response;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ErroResponse implements Serializable {
	private static final long serialVersionUID = 1L;
	private final int status;
    private final String mensagem;
    private final String timestamp;

    public ErroResponse(int status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now().toString();
    }

	public int getStatus() {
		return status;
	}

	public String getMensagem() {
		return mensagem;
	}

	public String getTimestamp() {
		return timestamp;
	}
}
