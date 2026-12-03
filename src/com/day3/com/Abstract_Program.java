package com.day3.com;


abstract class Rating{
	int ratingPoints;
	abstract void defaultRatingPoints();
}

class GrocerryRating extends Rating{
	void defaultRatingPoints() {
		this.ratingPoints= 1;
		
	}
}

class DroneRating extends Rating{
	void defaultRatingPoints() {
		this.ratingPoints= 4;
		
	}
public class Abstract_Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
