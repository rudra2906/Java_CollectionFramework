package com.system.flipkartsalelive;

import java.util.ArrayList;
import java.util.HashSet;

public class OrderDeduplication {

	public HashSet<OrderEvent> orderProcess(ArrayList<OrderEvent> event) {
		HashSet<OrderEvent> orderNoDuplicate = new HashSet<>();
		orderNoDuplicate.addAll(event);
		return orderNoDuplicate;
	}
}
