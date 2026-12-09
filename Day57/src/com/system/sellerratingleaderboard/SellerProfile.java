package com.system.sellerratingleaderboard;

public class SellerProfile implements Comparable {

	private String sellerId;
	private String storeName;
	private double rating;
	private int totalOrders;

	public SellerProfile(String sellerId, String storeName, double rating, int totalOrders) {
		this.sellerId = sellerId;
		this.storeName = storeName;
		this.rating = rating;
		this.totalOrders = validateOrders(totalOrders);
	}

	private int validateOrders(int value) {
		if (value > 0) {
			return value;
		} else {
			System.out.println("[Error] Value not found.");
			return 0;
		}
	}

	@Override
	public String toString() {
		return " Seller Id: " + this.sellerId + " Store Name: " + this.storeName + " Rating: " + this.rating
				+ " Total Orders:  " + this.totalOrders;
	}

	@Override
	public int compareTo(Object o) {
		SellerProfile profile = (SellerProfile) o;

		/*
		 * if (this.rating == profile.rating) { return 0; } else if (this.rating <
		 * profile.rating) { return 1; } else { return -1; }
		 */

		int ratingCompare = Double.compare(profile.rating, this.rating);
		if (ratingCompare != 0) 
		{
			return ratingCompare;
		}
		return profile.sellerId.compareTo(this.sellerId);
	}

}
