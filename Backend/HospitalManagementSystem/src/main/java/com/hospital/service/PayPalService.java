package com.hospital.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.paypal.http.HttpResponse;
import com.paypal.http.exceptions.HttpException;
import com.paypal.orders.*;

import com.paypal.core.PayPalHttpClient;

@Service
public class PayPalService {

    private final PayPalHttpClient client;

    public PayPalService(PayPalHttpClient client) {
        this.client = client;
    }

    // ✅ CREATE ORDER
    public String createOrder(Double amount) throws IOException {

        OrderRequest orderRequest = new OrderRequest();
        orderRequest.checkoutPaymentIntent("CAPTURE");

        AmountWithBreakdown amountBreakdown =
            new AmountWithBreakdown()
                .currencyCode("USD")
                .value(String.format("%.2f", amount));

        PurchaseUnitRequest purchaseUnit =
            new PurchaseUnitRequest().amountWithBreakdown(amountBreakdown);

        orderRequest.purchaseUnits(List.of(purchaseUnit));

        OrdersCreateRequest request =
            new OrdersCreateRequest().requestBody(orderRequest);

        HttpResponse<Order> response = client.execute(request);
        return response.result().id();
    }

    // ✅ CAPTURE ORDER
    public boolean captureOrder(String orderId) throws IOException {

        OrdersCaptureRequest request =
            new OrdersCaptureRequest(orderId);

        HttpResponse<Order> response = client.execute(request);
        return "COMPLETED".equals(response.result().status());
    }
}
