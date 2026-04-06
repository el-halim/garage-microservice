package com.renault.garages.domain;

import java.time.LocalTime;

public class OpeningTime {
	private LocalTime startTime;
	private LocalTime endTime;

	public OpeningTime() {
	}

	public OpeningTime(LocalTime startTime, LocalTime endTime) {
		this.startTime = startTime;
		this.endTime = endTime;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime t) {
		this.startTime = t;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime t) {
		this.endTime = t;
	}
}
