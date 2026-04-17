# Project Checklist: Online Banking Management System

## Phase 1: Documentation & Initial Setup ✅
- [x] Create README.md with project overview and tech stack
- [x] Create TASKS.md (this file)
- [x] Initialize Spring Boot 3.x project with Maven

## Phase 2: Database & Migrations (Flyway)
- [ ] Configure PostgreSQL (Neon) and Flyway
- [x] V1__Initial_Schema: Users, Roles, RefreshTokens
- [x] V2__Banking_Schema: Accounts, Transactions, Billers
- [x] V3__Fraud_Schema: FraudAlerts, IdempotencyKeys

## Phase 3: Domain Model & Auditing
- [x] Implement JPA Auditing (BaseEntity)
- [x] User - [ ] User & Role Entities (Soft Delete support) Role Entities (Soft Delete support)
- [x] Account Entity (SAV-/CHK- prefixing)
- [x] Transaction - [ ] Transaction & Biller Entities Biller Entities
- [x] FraudAlert Entity
- [x] IdempotencyKey Entity
- [x] RefreshToken Entity

## Phase 4: Security & Authentication
- [x] Environment variable configuration (Secrets)
- [x] JWT Utility (Access & Refresh Tokens)
- [x] JWT Authentication Filter
- [x] Custom UserDetailsService
- [x] Security Config (Role-based access)
- [x] Auth Controller (Login, Register, Refresh)

## Phase 5: Core Banking Features
- [x] API Versioning (/api/v1)
- [x] Account Number Generation Logic (SAV-/CHK- + 10-digit random)
- [x] Account Service: Create, List (Soft Delete check)
- [x] Transfer Service: Internal & Mocked External
- [x] **Idempotency Logic** for transfers
- [x] Bill Payment Service (Predefined Billers)

## Phase 6: Transaction History & Fraud Detection
- [x] Paginated Transaction History
- [x] Fraud Detection Logic (Velocity + Amount checks)
- [x] Fraud Alert Triggering
- [x] Admin: Manual fraud flag endpoint

## Phase 7: Admin & Observability
- [x] Admin User Management Endpoints
- [x] Admin Transaction/Fraud Monitoring Endpoints
- [x] Spring Boot Actuator Configuration

## Phase 8: Testing
- [x] Unit Test: Account Number Generation
- [x] Unit Tests: Fraud Rules, Transfer Logic
- [ ] Integration Tests: Auth, Transfers, Idempotency

## Phase 9: Deployment
- [x] Create Dockerfile (Multi-stage)
- [x] Create render.yaml
- [x] Test Docker build locally before submitting
- [x] Verify all secrets use ${ENV_VAR} placeholders (no hardcoded values)
- [x] Final application.properties check

## Phase 10: Completion
- [x] Final Review
- [x] Zip project
