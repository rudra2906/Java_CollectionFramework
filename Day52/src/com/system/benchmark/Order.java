package com.system.benchmark;

public class Order {

	private String orderId;
	private String orderAmount;

	public Order(String orderId, String orderAmount) {
		this.orderId = orderId;
		this.orderAmount = orderAmount;
	}

	public String getOrderId() {
		return this.orderId;
	}

	public String getOrderAmount() {
		return this.orderAmount;
	}

	public String toString() {
		return "OrderId: " + this.orderId + " OrderAmount: " + this.orderAmount;
	}

	@Override
	public boolean equals(Object obj) {
		boolean result = false;
		try {
			Order rp = (Order) obj;
			if (this.orderId.equals(rp.orderId)) {
				result = true;
			}
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());
		}
		return result;
	}
}
