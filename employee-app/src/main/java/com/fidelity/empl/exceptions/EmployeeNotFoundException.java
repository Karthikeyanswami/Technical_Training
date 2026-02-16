package com.fidelity.empl.exceptions;

@SuppressWarnings("serial")
public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException() {
		super("Employee Not Found Exception");
	}

}
