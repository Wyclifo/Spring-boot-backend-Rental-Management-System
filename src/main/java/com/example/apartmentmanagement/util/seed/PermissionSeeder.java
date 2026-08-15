package com.example.apartmentmanagement.util.seed;

import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.repository.PermissionRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Order(1)
@Component

public class PermissionSeeder implements CommandLineRunner {
    private final PermissionRepository permissionRepository;

    public PermissionSeeder(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public void run(String @NonNull ... args) {

        createPermission(
                "USER_CREATE",
                "Create system users"
        );

        createPermission(
                "USER_UPDATE",
                "Update system users"
        );

        createPermission(
                "USER_DEACTIVATE",
                "Deactivate system users"
        );


        createPermission(
                "PERMISSION_VIEW",
                "View permissions"
        );


        createPermission(
                "ROLE_ASSIGN",
                "Assign role to a user"
        );

        createPermission(
                "ROLE_VIEW_USER",
                "Assign role to a user"
        );


        createPermission(
                "ROLE_VIEW_ALL_USERS",
                "View all users"
        );

        createPermission(
                "ROLE_CREATE",
                "Create system roles"
        );

        createPermission(
                "PERMISSION_ASSIGN",
                "Assign permission to a role"
        );

        createPermission(
                "ROLE_VIEW",
                "View all roles"
        );

        createPermission(
                "PERMISSION_VIEW_ID",
                "View specific permission"

        );
        createPermission(
                "BLOCK_CREATE",
                "Create system blocks"
        );

        createPermission(
                "BLOCK_VIEW",
                "View blocks"
        );
        createPermission(
                "BLOCK_VIEW_BLOCK_ID",
                "View block ID"
        );

        createPermission(
                "BLOCK_DELETE",
                "Delete system blocks"
        );
        createPermission(
                "UNIT_CREATE",
                "Create system units"
        );
        createPermission(
                "UNIT_VIEW",
                "View units"

        );
        createPermission(
                "UNIT_VIEW_VACANT",
                "View vacant units"
        );
        createPermission(
                "UNIT_VIEW_OCCUPIED",
                "View occupied units"
        );
        createPermission(
                "UNIT_VIEW_MAINTAINANCE",
                "View maintenance units"
        );
        createPermission(
                "UNIT_UPDATE_STATUS",
                "Update system units"
        );
        createPermission(
                "UNIT_GET_STATUS",
                "Get system units"
        );
        createPermission(
                "REGISTER_TENANT",
                "Register system tenants"
        );
        createPermission(
                "GET_TENANT_BY_ID",
                "Get system tenants by id"
        );
        createPermission(
                "GET_ALL_TENANTS",
                "Get system tenants"
        );
        createPermission(
                "UPDATE_TENANT",
                "Update system tenants"
        );
        createPermission(
                "DELETE_TENANT",
                "Delete system tenants"
        );
        createPermission(
                "CREATE_LEASE",
                "Create system leases"
        );
        createPermission(
                "TRANSFER_TENANT",
                "Transfer system leases"
        );
        createPermission(
                "CREATE_LEASE",
                "Create system leases"
        );
        createPermission(
                "GET_LEASE_BY_ID",
                "Get system leases by id"

        );
        createPermission(
                "GET_ALL_LEASES",
                "Get system leases"
        );
        createPermission(
                "TERMINATE_LEASE",
                "Terminate system leases"
        );
        createPermission(
                "MAINTENANCE_CREATE",
                "Create maintenance requests"
        );

        createPermission(
                "MAINTENANCE_ASSIGN",
                "Assign technician to maintenance request"
        );

        createPermission(
                "MAINTENANCE_UPDATE",
                "Update maintenance request details"
        );

        createPermission(
                "MAINTENANCE_VIEW_ALL",
                "View all maintenance requests"
        );

        createPermission(
                "MAINTENANCE_VIEW_TENANT",
                "View maintenance requests by tenant"
        );

        createPermission(
                "MAINTENANCE_VIEW_STATUS",
                "View maintenance requests filtered by status"
        );
        createPermission(
                "VISITOR_REGISTER",
                "Register a new visitor"
        );

        createPermission(
                "VISITOR_CHECKIN",
                "Check in a visitor manually"
        );

        createPermission(
                "VISITOR_APPROVE",
                "Approve visitor entry"
        );

        createPermission(
                "VISITOR_DENY",
                "Deny visitor entry"
        );

        createPermission(
                "VISITOR_CHECKOUT",
                "Check out a visitor"
        );

        createPermission(
                "VISITOR_VIEW_HISTORY",
                "View visitor history"
        );

        createPermission(
                "VISITOR_GENERATE_PASS",
                "Generate visitor PDF pass"
        );

        createPermission(
                "VISITOR_QR_GENERATE",
                "Generate visitor QR code"
        );

        createPermission(
                "VISITOR_QR_CHECKIN",
                "Check in visitor using QR code"
        );
        createPermission(
                "INVOICE_GENERATE",
                "Generate new invoices"
        );

        createPermission(
                "INVOICE_VIEW_ALL",
                "View all invoices"
        );

        createPermission(
                "INVOICE_VIEW_SINGLE",
                "View a single invoice by ID"
        );

        createPermission(
                "INVOICE_MARK_PAID",
                "Mark invoice as paid"
        );

        createPermission(
                "INVOICE_UPDATE_OVERDUE",
                "Update overdue invoice statuses"
        );
        createPermission(
                "MPESA_STK_PUSH",
                "Initiate M-Pesa STK Push payment"
        );
        createPermission(
                "PAYMENT_PROCESS",
                "Process a payment transaction"
        );

        createPermission(
                "PAYMENT_VIEW_INVOICE",
                "View payments for a specific invoice"
        );

        createPermission(
                "PAYMENT_REVERSE",
                "Reverse or refund a payment"
        );
        createPermission(
                "RECEIPT_DOWNLOAD",
                "Download payment receipt PDF"
        );
        createPermission(
                "EXPENSE_CREATE",
                "Create new expense records"
        );

        createPermission(
                "EXPENSE_UPDATE",
                "Update existing expenses"
        );

        createPermission(
                "EXPENSE_VIEW_SINGLE",
                "View a single expense by ID"
        );

        createPermission(
                "EXPENSE_VIEW_ALL",
                "View all expenses"
        );

        createPermission(
                "EXPENSE_DELETE",
                "Delete expense records"
        );

        createPermission(
                "EXPENSE_VIEW_REPORT",
                "View monthly expense reports"
        );
        createPermission(
                "COMPLAINT_SUBMIT",
                "Submit a new complaint"
        );

        createPermission(
                "COMPLAINT_ASSIGN",
                "Assign complaint to staff or technician"
        );

        createPermission(
                "COMPLAINT_UPDATE",
                "Update complaint details or status"
        );

        createPermission(
                "COMPLAINT_VIEW_ALL",
                "View all complaints in the system"
        );

        createPermission(
                "COMPLAINT_VIEW_SINGLE",
                "View a single complaint by ID"
        );

        createPermission(
                "COMPLAINT_VIEW_TENANT",
                "View complaints submitted by a tenant"
        );

        createPermission(
                "COMPLAINT_VIEW_STATUS",
                "View complaints filtered by status"
        );
        createPermission(
                "DASHBOARD_VIEW_ADMIN",
                "View admin dashboard metrics"
        );

        createPermission(
                "DASHBOARD_VIEW_ACCOUNTANT",
                "View accountant financial dashboard"
        );

        createPermission(
                "DASHBOARD_VIEW_TENANT",
                "View tenant personal dashboard"
        );
        createPermission(
                "USER_ACTIVATE",
                "Activate user"
        );
        createPermission(
                "UNIT_UPDATE",
                "Update unit"
        );
        createPermission(
                "UNIT_DELETE",
                "Delete unit"
        );
        createPermission(
                "BLOCK_UPDATE",
                "Update block"
        );
    }


    private void createPermission(
            String name,
            String description
    ) {

        if (!permissionRepository.existsByName(name)) {

            Permission permission =
                    new Permission();

            permission.setName(name);
            permission.setDescription(description);

            permissionRepository.save(permission);

            System.out.println(
                    "Permission Created: " + name
            );
        }
    }
}
