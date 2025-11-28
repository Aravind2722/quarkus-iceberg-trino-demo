package com.salescode.paths;

import com.salescode.models.Employee;
import com.salescode.services.TrinoEmployeeService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/employees")
public class EmployeeResource {

    @Inject
    TrinoEmployeeService trinoEmployeeService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> listEmployees() {
        return trinoEmployeeService.listEmployees();
    }
}
