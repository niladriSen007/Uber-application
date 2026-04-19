package com.uber.Uber.application.service.driver;

import com.uber.Uber.application.dto.DriverRequest;
import com.uber.Uber.application.dto.DriverResponse;

public interface IDriverWrite {
    DriverResponse create(DriverRequest request);
    DriverResponse update(Long id, DriverRequest request);
    void deleteById(Long id);
}
