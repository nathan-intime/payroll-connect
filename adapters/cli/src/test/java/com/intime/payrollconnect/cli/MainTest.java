package com.intime.payrollconnect.cli;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

  @Test
  void mainClassLoads() {
    // If the class loads, the module + classpath are wired correctly
    assertTrue(Main.class != null);
  }
}
