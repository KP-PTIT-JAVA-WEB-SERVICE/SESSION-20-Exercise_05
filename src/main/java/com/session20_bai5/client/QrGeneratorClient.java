package com.session20_bai5.client;

import com.session20_bai5.dto.QrRequest;
import com.session20_bai5.dto.QrResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "qr-generator", url = "${qr.service.url}")
public interface QrGeneratorClient {

    @PostMapping("/api/qr/generate")
    QrResponse generateQrCode(@RequestBody QrRequest qrRequest);
}
