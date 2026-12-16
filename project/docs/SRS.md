# SOFTWARE REQUIREMENTS SPECIFICATION (SRS)

# Mangala Venues

_Every Occasion. Every Space. Every Celebration._

| Project Information | Details                             |
| ------------------- | ----------------------------------- |
| Project ID          | JFS-59                              |
| Project Title       | Wedding Hall & Venue Booking System |
| Application Name    | Mangala Venues                      |
| Project Type        | Java Full Stack Web Application     |
| Prepared By         | Sudarsana M                         |
| Document Version    | 1.0                                 |
| Date                |  December 2026                    |
| Document Status     | Initial Requirements Baseline       |

---

# 1. Introduction

## 1.1 Purpose

This Software Requirements Specification defines the functional requirements, non-functional requirements, business rules, system architecture, user roles and acceptance criteria for Mangala Venues.

The document serves as a reference throughout the design, development, testing and deployment of the application.

## 1.2 Project Overview

Mangala Venues is a web-based event venue discovery, comparison, customization and booking platform.

The application allows customers to discover suitable venues based on their celebration type, location, date, guest capacity, budget, venue style, infrastructure and facilities.

Venue owners can register their properties, manage individual halls, configure packages, maintain availability, handle bookings and monitor business performance.

Administrators manage platform users, verify venue owners, approve venue listings and monitor platform activities.

## 1.3 Project Scope

The application supports traditional and modern celebrations, including weddings, engagements, puberty ceremonies, ear piercing ceremonies, baby showers, birthdays and corporate events.

The planned application consists of:

- 32 main application pages.
- Three authenticated user roles.
- One common login page.
- Two registration pages.
- Three role-based dashboards.
- 15 initial event categories.
- 10 initial venue categories.
- 20 functional modules.
- 38 preliminary database tables.
- Three backend microservices.
- One API Gateway.
- One responsive frontend application.

The final database structure may change during detailed database design.

## 1.4 Definitions and Abbreviations

| Term        | Definition                                        |
| ----------- | ------------------------------------------------- |
| SRS         | Software Requirements Specification               |
| API         | Application Programming Interface                 |
| JWT         | JSON Web Token                                    |
| RBAC        | Role-Based Access Control                         |
| CRUD        | Create, Read, Update and Delete                   |
| ERD         | Entity Relationship Diagram                       |
| UI          | User Interface                                    |
| UX          | User Experience                                   |
| ORM         | Object Relational Mapping                         |
| DTO         | Data Transfer Object                              |
| AC          | Air Conditioning                                  |
| Venue       | A property available for hosting events           |
| Venue Space | An individually bookable hall, lawn or event area |
| Session     | A predefined booking time period                  |
| Quotation   | An itemized estimate of event expenses            |

---

# 2. Problem Statement

Traditional venue booking processes often require customers to visit multiple properties, contact venue owners individually and manually compare prices and facilities.

Common challenges include:

- Difficulty finding venues suitable for specific celebrations.
- Limited information about venue capacity and infrastructure.
- Lack of transparent pricing.
- Difficulty identifying small but luxurious venues.
- Unclear availability of halls and booking sessions.
- Insufficient information about guest rooms and accommodation.
- Lack of maintenance and renovation information.
- Limited package customization.
- Risk of duplicate reservations.
- Manual payment and booking management.
- Difficulty comparing multiple venues.
- Limited business analytics for venue owners.

These challenges increase the time and effort required to organize celebrations.

---

# 3. Proposed Solution

Mangala Venues provides a centralized digital platform connecting customers and venue owners.

The application enables customers to:

- Discover venues based on their specific event requirements.
- Compare venues using detailed information.
- Check real-time booking availability.
- Select individual halls or entire properties.
- Customize packages and additional services.
- Request quotations and physical site visits.
- Complete simulated advance and balance payments.
- Manage reservations and submit reviews.

Venue owners receive a dedicated business portal to manage their properties, facilities, pricing, availability, customer requests and revenue.

Administrators ensure platform quality through verification, approval and monitoring processes.

---

# 4. Project Objectives

1. Simplify the venue discovery and booking process.
2. Support multiple traditional and modern event categories.
3. Provide transparent venue information and pricing.
4. Enable independent selection of venue size, style and budget.
5. Support individual hall and entire property reservations.
6. Provide detailed infrastructure and accommodation information.
7. Improve transparency through maintenance records.
8. Allow customers to customize event packages.
9. Prevent double booking through database constraints and transaction management.
10. Provide secure authentication and role-based authorization.
11. Enable venue owners to manage business operations digitally.
12. Provide useful business reports and analytics.
13. Demonstrate Java Full Stack development concepts.
14. Develop a responsive, maintainable and scalable application.

---

# 5. User Roles and Permissions

## 5.1 Guest

A guest is an unauthenticated visitor.

Permissions:

- View the homepage.
- Explore event categories.
- Search and filter venues.
- View approved venue listings.
- Compare venues.
- View public reviews.
- Access contact and help information.

Guests must register or log in before making reservations or submitting customer requests.

## 5.2 Customer

A customer is a registered user who searches for and books event venues.

Permissions:

- Register and log in.
- Manage personal profile.
- Search and compare venues.
- Save favourite venues.
- Check availability.
- Customize event packages.
- Request quotations.
- Request site visits.
- Submit enquiries.
- Create bookings.
- Make simulated payments.
- View booking history.
- Cancel or request rescheduling.
- Submit reviews after completed events.
- Receive notifications.

## 5.3 Venue Owner

A venue owner is a registered business user who manages event properties.

Permissions:

- Register a business account.
- Submit verification information.
- Manage business profile.
- Register multiple venues.
- Add individual venue spaces.
- Manage infrastructure and facilities.
- Manage accommodation.
- Maintain maintenance records.
- Upload venue photographs.
- Configure packages and additional services.
- Configure prices and policies.
- Manage availability.
- View and manage bookings for owned venues.
- Respond to enquiries.
- Manage site visits.
- Prepare customized quotations.
- View revenue and business reports.

Venue owners must receive administrator approval before publishing venue listings.

## 5.4 Administrator

An administrator manages the platform.

Permissions:

- Log in using a securely provisioned administrator account.
- Manage customer accounts.
- Verify and approve venue owners.
- Review and approve venue listings.
- Manage event and venue categories.
- Monitor bookings.
- Monitor simulated payments and refunds.
- Moderate reviews and complaints.
- Suspend accounts or listings when necessary.
- View platform reports and analytics.

Public administrator registration is not permitted.

## 5.5 Authentication Structure

The application shall provide:

- One common login page.
- One customer registration page.
- One venue owner registration page.
- One password recovery workflow.
- Three role-specific dashboards.

The system shall identify the authenticated user's role and redirect the user to the appropriate dashboard.

---

# 6. Event and Venue Categories

## 6.1 Supported Event Categories

| ID  | Event Category        | Tamil Name           |
| --- | --------------------- | -------------------- |
| 1   | Wedding               | திருமணம்             |
| 2   | Engagement            | நிச்சயதார்த்தம்      |
| 3   | Reception             | வரவேற்பு விழா        |
| 4   | Puberty Ceremony      | மஞ்சள் நீராட்டு விழா |
| 5   | Ear Piercing Ceremony | காது குத்து விழா     |
| 6   | Sandangu / Nalangu    | சடங்கு / நலங்கு      |
| 7   | Baby Shower           | வளைகாப்பு / சீமந்தம் |
| 8   | Naming Ceremony       | பெயர் சூட்டு விழா    |
| 9   | Birthday Party        | பிறந்தநாள் விழா      |
| 10  | Wedding Anniversary   | திருமண ஆண்டு விழா    |
| 11  | Housewarming          | புதுமனை புகுவிழா     |
| 12  | Family Gathering      | குடும்ப விழா         |
| 13  | Corporate Event       | நிறுவன நிகழ்ச்சி     |
| 14  | Religious Event       | ஆன்மீக நிகழ்ச்சி     |
| 15  | Other Celebrations    | பிற விழாக்கள்        |

Event categories shall be maintained dynamically in the database.

## 6.2 Venue Categories

1. Traditional Marriage Hall.
2. Mini Function Hall.
3. Grand Luxury Mahal.
4. Hotel Banquet Hall.
5. Outdoor Lawn.
6. Resort.
7. Private Villa.
8. Community Hall.
9. Rooftop Venue.
10. Conference and Event Centre.

## 6.3 Capacity Classification

| Venue Size | Guest Capacity  |
| ---------- | --------------- |
| Intimate   | 1–50            |
| Small      | 51–150          |
| Medium     | 151–300         |
| Large      | 301–750         |
| Grand      | 751–1,500       |
| Mega       | 1,501 and above |

Actual booking capacity shall depend on the safe occupancy and available facilities of the selected venue space.

## 6.4 Venue Style Classification

- Simple.
- Traditional.
- Modern.
- Elegant.
- Luxury.
- Ultra Luxury.

Venue size, guest capacity, style and price shall be treated as independent search criteria.

For example, a customer may search for a small, ultra-luxury venue suitable for 100 guests.

---

# 7. Application Sitemap

The application shall contain 32 main pages. Additional functionality shall be implemented through reusable components, tabs, modals and multi-step forms.

## 7.1 Public Website — 6 Pages

| No. | Page             | Purpose                                                      |
| --- | ---------------- | ------------------------------------------------------------ |
| 1   | Home             | Event categories, featured venues and search                 |
| 2   | Explore Venues   | Search, filters and recommendations                          |
| 3   | Venue Details    | Spaces, facilities, rooms, maintenance, packages and reviews |
| 4   | Compare Venues   | Side-by-side venue comparison                                |
| 5   | About Us         | Platform information                                         |
| 6   | Contact and Help | Contact information and FAQs                                 |

## 7.2 Authentication — 4 Pages

| No. | Page                     | Purpose                            |
| --- | ------------------------ | ---------------------------------- |
| 7   | Login                    | Common authentication              |
| 8   | Customer Registration    | Customer account creation          |
| 9   | Venue Owner Registration | Business account creation          |
| 10  | Password Recovery        | Forgot and reset password workflow |

## 7.3 Customer Portal — 8 Pages

| No. | Page                      | Purpose                                                 |
| --- | ------------------------- | ------------------------------------------------------- |
| 11  | Customer Dashboard        | Upcoming events, notifications and payment overview     |
| 12  | My Profile                | Personal information and account settings               |
| 13  | Wishlist                  | Saved venues                                            |
| 14  | Booking and Customization | Availability, packages, rooms and additional services   |
| 15  | Checkout                  | Booking summary, payment and confirmation               |
| 16  | My Bookings               | Booking history, details, cancellation and rescheduling |
| 17  | Enquiries and Site Visits | Customer requests and custom quotations                 |
| 18  | My Reviews                | Submit and manage reviews                               |

## 7.4 Venue Owner Portal — 10 Pages

| No. | Page                           | Purpose                                |
| --- | ------------------------------ | -------------------------------------- |
| 19  | Owner Dashboard                | Business overview                      |
| 20  | Business Profile               | Business and owner information         |
| 21  | My Venues                      | Manage owned properties                |
| 22  | Venue Registration and Editing | Multi-step venue management form       |
| 23  | Packages and Pricing           | Packages, add-ons, prices and policies |
| 24  | Availability Calendar          | Sessions and blocked dates             |
| 25  | Booking Management             | Reservations and payment status        |
| 26  | Customer Requests              | Enquiries, quotations and site visits  |
| 27  | Maintenance Management         | Maintenance and renovation history     |
| 28  | Revenue and Reports            | Business analytics                     |

## 7.5 Administrator Portal — 4 Pages

| No. | Page                           | Purpose                                     |
| --- | ------------------------------ | ------------------------------------------- |
| 29  | Admin Dashboard                | Platform overview and analytics             |
| 30  | User Management                | Customer and owner management               |
| 31  | Venue Management               | Approvals, documents and categories         |
| 32  | Booking and Payment Management | Reservations, refunds and review moderation |

---

# 8. Functional Requirements

The following requirements define the 20 functional modules of the application.

## FR-01: Authentication and Authorization

- The system shall support customer and venue owner registration.
- The system shall validate email uniqueness.
- The system shall securely hash passwords using BCrypt.
- The system shall authenticate users using valid credentials.
- The system shall issue JWT access tokens.
- The system shall enforce role-based authorization.
- The system shall support password recovery using expiring, single-use reset tokens.
- The system shall support logout and profile management.
- Suspended accounts shall not access protected functionality.

## FR-02: Event Management

- The system shall maintain event categories.
- Owners shall select multiple supported event types.
- Customers shall search using event categories.
- Owners shall configure event-specific packages.
- Customers shall provide special event requirements.
- Administrators shall manage event categories.

## FR-03: Venue Management

- Owners shall create, view, update and deactivate their venues.
- Owners shall provide venue name, description and establishment date.
- Owners shall specify venue category, style and location.
- Owners shall provide business contact information.
- Administrators shall approve or reject venue listings.
- Only approved and active venues shall appear in public search results.

## FR-04: Venue Space Management

- A property shall support multiple bookable spaces.
- Owners shall specify hall name, floor number and area.
- Owners shall define seating, floating and dining capacity.
- Owners shall specify indoor or outdoor spaces.
- Owners shall configure individual space pricing.
- Customers shall book individual spaces or an entire property where supported.
- The system shall consider shared resource limitations.

## FR-05: Facilities and Accommodation

The system shall support detailed information about:

- Full AC, partial AC and non-AC spaces.
- Dining halls and kitchens.
- Guest rooms and accommodation capacity.
- Bridal and groom rooms.
- Attached bathrooms and hot water.
- Car, bike and bus parking.
- Lift and wheelchair accessibility.
- Generator and power backup.
- Wi-Fi and sound systems.
- Stage and lighting facilities.
- Drinking water and restrooms.
- Decoration and photography areas.

Owners shall specify whether facilities are included in rental pricing or charged separately.

## FR-06: Maintenance and Safety

- Owners shall provide venue establishment and renovation information.
- Owners shall record general maintenance activities.
- Owners shall record AC servicing.
- Owners shall record electrical and plumbing maintenance.
- Owners shall specify cleaning frequency.
- Owners shall maintain pest control information.
- Owners shall provide relevant safety information and documents.
- Maintenance records shall preserve historical information.
- Owners shall block affected spaces during maintenance.
- Owner-reported information shall be distinguished from verified information.

## FR-07: Smart Venue Search

Customers shall search and filter venues using:

- Event type.
- City and location.
- Event date.
- Booking session.
- Guest count.
- Venue category.
- Venue size.
- Venue style and luxury level.
- Minimum and maximum budget.
- AC availability.
- Accommodation availability.
- Required facilities.
- Ratings.

The system shall support sorting, pagination and rule-based venue recommendations.

## FR-08: Venue Gallery

- Owners shall upload venue photographs.
- Owners shall select a cover photograph.
- Images shall support categories such as exterior, hall, stage, dining, accommodation and parking.
- The system shall validate supported image formats and file sizes.
- The system shall optimize image delivery.
- Customers shall browse categorized venue photographs.

## FR-09: Packages and Additional Services

- Owners shall create event packages.
- Owners shall configure package names, descriptions and prices.
- Owners shall define included services.
- Owners shall configure additional services.
- Additional services may use fixed or quantity-based pricing.
- Customers shall customize available packages.
- The system shall prevent invalid service combinations.

Supported services may include catering, decoration, photography, accommodation, makeup and traditional music.

## FR-10: Availability Management

- Owners shall manage space availability through a calendar.
- The system shall support morning, evening and full-day sessions.
- Owners shall block dates or sessions.
- The system shall consider maintenance closures.
- The system shall support temporary reservation holds.
- Expired reservation holds shall be released.
- The system shall prevent overlapping reservations.
- Full-day reservations shall block all included atomic sessions.

## FR-11: Booking Management

- Customers shall select an available venue space.
- Customers shall select event type, date and session.
- Customers shall provide guest count.
- The system shall validate venue capacity.
- Customers shall select packages and additional services.
- The system shall calculate the booking amount.
- The system shall generate a unique booking reference.
- Customers and owners shall view relevant booking information.
- The system shall maintain booking status and history.

## FR-12: Quotation and Customization

- Customers shall build customized event packages.
- The system shall generate itemized price estimates.
- Customers shall submit custom quotation requests.
- Owners shall prepare quotations based on requirements.
- Customers shall accept or reject quotations.
- Quotations shall have an expiry date.
- Accepted quotations shall be revalidated before reservation.
- Customers shall download quotation details.

## FR-13: Payment Management

- The system shall provide simulated payment functionality.
- Customers shall make advance payments.
- Customers shall make remaining balance payments.
- The system shall maintain payment transaction records.
- Successful advance payments shall confirm valid reservations.
- The system shall calculate pending balances.
- Customers shall view payment receipts.
- Duplicate payment requests shall not create duplicate successful transactions.
- The system shall support simulated refunds.

No real financial transactions shall be processed in the initial project.

## FR-14: Cancellation and Rescheduling

- Customers shall cancel eligible bookings.
- The system shall record cancellation reasons.
- The system shall calculate applicable cancellation charges.
- The system shall calculate eligible simulated refunds.
- Cancelled reservations shall release reserved resources.
- Customers shall request alternative dates or sessions.
- The system shall validate availability before rescheduling.
- Failed rescheduling shall preserve the original valid reservation.

## FR-15: Enquiries and Site Visits

- Customers shall submit venue-related enquiries.
- Owners shall respond to enquiries for their venues.
- The system shall preserve enquiry conversation history.
- Customers shall request physical venue visits.
- Owners shall confirm or reject visit requests.
- Customers shall view appointment status.
- The system shall prevent unauthorized access to private conversations.

## FR-16: Wishlist and Comparison

- Customers shall save favourite venues.
- Customers shall remove saved venues.
- Guests and customers shall compare up to three venues.
- Comparison shall include capacity, pricing, facilities, accommodation, maintenance and ratings.

## FR-17: Reviews and Ratings

- Customers shall review completed bookings.
- The system shall prevent duplicate reviews for the same booking.
- Customers shall provide an overall rating.
- Customers shall optionally rate cleanliness, maintenance, facilities, food, staff behaviour and value for money.
- Administrators shall moderate inappropriate reviews.
- Approved reviews shall appear on public venue pages.

## FR-18: Notifications

The system shall provide in-application notifications for:

- Booking confirmation.
- Payment confirmation.
- Upcoming events.
- Pending balance payments.
- Quotation updates.
- Site visit updates.
- Booking cancellation.
- Venue and owner approval updates.

Users shall mark notifications as read.

## FR-19: Reports and Analytics

Venue owners shall view:

- Total bookings.
- Upcoming events.
- Monthly revenue.
- Pending payments.
- Venue occupancy.
- Cancellation statistics.
- Popular event categories.

Administrators shall view platform-wide user, venue, booking and payment statistics.

Revenue reports shall distinguish collected payments, refunds and outstanding balances.

## FR-20: Administration and Verification

- Administrators shall manage user accounts.
- Administrators shall approve or reject venue owners.
- Administrators shall review venue documents.
- Administrators shall approve or reject venue listings.
- Administrators shall manage event and venue categories.
- Administrators shall monitor reservations and simulated transactions.
- Administrators shall moderate reviews and reported listings.
- Administrators shall suspend accounts or listings where appropriate.
- Administrative actions shall be restricted to authorized users.

---

# 9. Venue Registration Requirements

Venue registration shall use a multi-step form.

## Step 1: Basic Information

- Venue name.
- Description.
- Establishment date.
- Venue category.
- Venue style.
- Ownership information.
- Business contact details.

## Step 2: Location

- Street address.
- City.
- District.
- State.
- PIN code.
- Landmark.
- Geographic coordinates, where available.
- Accessibility information.

## Step 3: Infrastructure and Spaces

- Number of floors.
- Total property area.
- Individual hall names.
- Hall area.
- Floor number.
- Seating capacity.
- Floating capacity.
- Dining capacity.
- Stage dimensions.
- Indoor or outdoor classification.

## Step 4: Facilities

- Air conditioning.
- Parking capacity.
- Kitchen and dining facilities.
- Generator.
- Lift.
- Accessibility.
- Restrooms.
- Wi-Fi.
- Lighting and sound facilities.

## Step 5: Accommodation

- Room types.
- Number of rooms.
- AC and non-AC rooms.
- Bridal and groom rooms.
- Overnight capacity.
- Room charges.
- Check-in and check-out policies.

## Step 6: Maintenance and Safety

- Last renovation date.
- Last general maintenance date.
- AC servicing date.
- Cleaning frequency.
- Electrical and plumbing maintenance.
- Pest control.
- Emergency exits.
- Relevant safety documents.

## Step 7: Supported Events

Owners shall select one or more supported event categories.

## Step 8: Packages, Pricing and Policies

- Session rental prices.
- Package prices.
- Additional service prices.
- Advance payment requirements.
- Catering restrictions.
- Decoration restrictions.
- Overtime charges.
- Cancellation and rescheduling policies.

## Step 9: Photographs and Documents

Owners shall upload categorized photographs and relevant verification documents.

## Step 10: Preview and Submission

Owners shall review the information and submit the venue for administrator approval.

---

# 10. Business Rules

## BR-01: Account Management

- Email addresses shall be unique.
- Users shall access functionality according to their assigned roles.
- Public registration shall not allow administrator role assignment.
- Venue owners shall only modify their own properties.
- Customers shall only access their own private bookings and payment records.

## BR-02: Venue Publication

- Only approved and active venues shall be publicly visible.
- Owners must be approved before publishing venues.
- Material changes to verified information may require renewed approval.
- Inactive venues shall not accept new reservations.

## BR-03: Guest Capacity

- Guest count must be a positive integer.
- Guest count shall not exceed the safe capacity of the selected space.
- Shared facilities shall be considered when determining simultaneous event capacity.

## BR-04: Booking Sessions

The initial proposed sessions are:

| Session  | Proposed Time        |
| -------- | -------------------- |
| Morning  | 6:00 AM–2:00 PM      |
| Evening  | 4:00 PM–11:00 PM     |
| Full Day | Both atomic sessions |

The gap between sessions allows preparation and cleaning.

Exact session times and overnight event handling shall be finalized during detailed design.

## BR-05: Double Booking Prevention

- A space shall not have more than one active reservation for the same date and atomic session.
- Full-day reservations shall reserve both atomic sessions.
- Entire property reservations shall reserve all included spaces.
- Simultaneous reservations shall consider shared resource restrictions.
- Reservations shall be created using database transactions and uniqueness constraints.
- Expired holds and eligible cancellations shall release reserved resources.
- Concurrent booking attempts shall not result in duplicate confirmed reservations.

## BR-06: Pricing

- Monetary values shall use Java BigDecimal and MySQL DECIMAL.
- Pricing shall be calculated and validated on the backend.
- The system shall support fixed and quantity-based prices.
- The system shall support weekday, weekend and seasonal pricing.
- Booking prices shall be preserved as historical snapshots.
- Future price changes shall not modify existing confirmed booking totals.

The booking total may include:

Venue Rental + Catering + Decoration + Accommodation + Additional Services + Applicable Charges - Discounts.

## BR-07: Advance and Balance Payment

- The advance percentage shall be configurable.
- A proposed default advance percentage is 30%.
- The balance amount shall equal the total amount minus valid collected payments, accounting for applicable adjustments.
- Payment amounts shall not exceed the payable amount.
- Failed payments shall not confirm bookings.
- Payment deadlines shall be displayed to customers.

## BR-08: Cancellation and Refunds

- Cancellation eligibility shall depend on booking status and applicable policy.
- Refunds shall not exceed eligible collected payments.
- Refund transactions shall be recorded.
- Cancellation shall release reserved resources according to the applicable rules.

## BR-09: Maintenance

- Spaces under maintenance shall not accept conflicting reservations.
- Maintenance history shall be preserved.
- Owners shall not silently overwrite historical maintenance records.
- Maintenance closures affecting confirmed bookings shall require a controlled resolution process.

## BR-10: Reviews

- Only customers with completed bookings shall submit booking-based reviews.
- Ratings shall be between 1 and 5.
- Reviews shall be associated with valid booking references.

---

# 11. Non-Functional Requirements

| ID     | Requirement       | Specification                                                                                 |
| ------ | ----------------- | --------------------------------------------------------------------------------------------- |
| NFR-01 | Performance       | Venue search shall target response times below 600 milliseconds under defined test conditions |
| NFR-02 | Security          | JWT authentication, BCrypt password hashing and role-based authorization                      |
| NFR-03 | Data Consistency  | Prevent duplicate reservations and inconsistent payment records                               |
| NFR-04 | Responsiveness    | Support mobile, tablet and desktop layouts                                                    |
| NFR-05 | Usability         | Provide clear navigation, forms and validation messages                                       |
| NFR-06 | Scalability       | Use independently structured microservices                                                    |
| NFR-07 | Maintainability   | Follow layered architecture and reusable components                                           |
| NFR-08 | Reliability       | Use transactions, validation and exception handling                                           |
| NFR-09 | Image Performance | Optimize images and support lazy loading                                                      |
| NFR-10 | Accessibility     | Provide readable text, keyboard navigation and accessible forms                               |
| NFR-11 | Privacy           | Protect personal information and verification documents                                       |
| NFR-12 | Testability       | Support unit, integration and end-to-end testing                                              |
| NFR-13 | Configuration     | Store sensitive configuration outside source code                                             |
| NFR-14 | Logging           | Record operational errors without exposing sensitive information                              |
| NFR-15 | Compatibility     | Support modern web browsers                                                                   |

Performance targets shall be verified using documented datasets, workloads and test environments.

---

# 12. System Architecture

## 12.1 Architecture Overview

Mangala Venues shall use a microservice-based architecture.

The React frontend shall communicate with backend services through an API Gateway.

Each backend microservice shall manage its own logical MySQL database schema.

## 12.2 Application Components

| Component       | Proposed Port | Responsibility                                 |
| --------------- | ------------- | ---------------------------------------------- |
| React Frontend  | 5173          | User interface                                 |
| API Gateway     | 8080          | Routing and common request handling            |
| Auth Service    | 8081          | Authentication, users, roles and profiles      |
| Venue Service   | 8082          | Venue information, spaces, packages and search |
| Booking Service | 8083          | Reservations, payments and customer requests   |
| MySQL           | 3306          | Persistent data storage                        |

Ports may be adjusted according to the development environment.

## 12.3 Auth Service

Responsibilities:

- Customer registration.
- Owner registration.
- Authentication.
- JWT management.
- Role-based authorization.
- User profiles.
- Owner approval.
- Password recovery.
- Notifications.

## 12.4 Venue Service

Responsibilities:

- Venue categories.
- Event categories.
- Venue management.
- Space management.
- Facilities and accommodation.
- Maintenance records.
- Venue documents.
- Images.
- Packages and additional services.
- Pricing rules.
- Search and filtering.
- Wishlist.
- Reviews.

## 12.5 Booking Service

Responsibilities:

- Authoritative reservation management.
- Availability conflict validation.
- Booking holds.
- Booking confirmation.
- Payments.
- Cancellation and refunds.
- Rescheduling.
- Enquiries.
- Site visits.
- Quotations.
- Revenue reports.

## 12.6 API Gateway

Responsibilities:

- Request routing.
- Authentication checks.
- CORS configuration.
- Common request handling.

Each protected backend service shall also enforce appropriate authorization.

## 12.7 Service Communication

Backend services shall communicate using secured REST APIs and OpenFeign.

Cross-service operations shall include failure handling and consistency checks.

---

# 13. Preliminary Database Requirements

The initial database design contains 38 proposed tables distributed across three schemas.

## 13.1 Authentication Database — auth_db

| No. | Table                 | Purpose                  |
| --- | --------------------- | ------------------------ |
| 1   | users                 | User account information |
| 2   | roles                 | User roles               |
| 3   | customer_profiles     | Customer details         |
| 4   | owner_profiles        | Business owner details   |
| 5   | password_reset_tokens | Secure password recovery |
| 6   | notifications         | User notifications       |

## 13.2 Venue Database — venue_db

| No. | Table             | Purpose                              |
| --- | ----------------- | ------------------------------------ |
| 1   | venues            | Property information                 |
| 2   | venue_categories  | Venue classifications                |
| 3   | event_types       | Supported celebrations               |
| 4   | venue_event_types | Venue-event relationships            |
| 5   | venue_spaces      | Individual bookable spaces           |
| 6   | venue_images      | Categorized photographs              |
| 7   | amenities         | Facility definitions                 |
| 8   | venue_amenities   | Property-level facilities            |
| 9   | space_amenities   | Space-level facilities               |
| 10  | venue_rooms       | Accommodation information            |
| 11  | venue_maintenance | Maintenance history                  |
| 12  | venue_policies    | Venue rules and restrictions         |
| 13  | venue_documents   | Verification documents               |
| 14  | packages          | Event packages                       |
| 15  | add_ons           | Additional services                  |
| 16  | availability      | Owner-defined schedules and closures |
| 17  | pricing_rules     | Configurable pricing                 |
| 18  | wishlists         | Customer favourites                  |
| 19  | reviews           | Booking-based reviews                |
| 20  | review_ratings    | Category-wise ratings                |

## 13.3 Booking Database — booking_db

| No. | Table              | Purpose                        |
| --- | ------------------ | ------------------------------ |
| 1   | bookings           | Customer reservations          |
| 2   | booking_slots      | Active reservation allocations |
| 3   | booking_addons     | Selected additional services   |
| 4   | payments           | Simulated payment transactions |
| 5   | cancellations      | Cancellation records           |
| 6   | refunds            | Simulated refund records       |
| 7   | enquiries          | Customer enquiries             |
| 8   | enquiry_messages   | Enquiry conversations          |
| 9   | site_visits        | Venue visit appointments       |
| 10  | quotation_requests | Customer requirements          |
| 11  | quotations         | Owner-generated quotations     |
| 12  | quotation_items    | Itemized quotation details     |

## 13.4 Database Design Principles

- Each table shall have a primary key.
- Related tables within a service shall use foreign keys.
- Cross-service references shall be validated through service APIs.
- Database normalization shall be applied up to Third Normal Form where appropriate.
- Financial snapshots shall preserve historical booking prices.
- Unique constraints shall prevent duplicate active reservation allocations.
- Database indexes shall support efficient search operations.
- Sensitive credentials shall not be stored as plain text.
- Database migrations shall be version-controlled.

The Booking Service shall be the authoritative source of active reservations. Venue availability schedules shall not independently confirm bookings.

The final design may require additional tables for shared resources, package items, room reservations, booking history, audit records and rescheduling history.

---

# 14. Technology Stack

| Layer                 | Technology                    |
| --------------------- | ----------------------------- |
| UI/UX Design          | Figma                         |
| Frontend              | React.js                      |
| Frontend Language     | TypeScript                    |
| Styling               | Tailwind CSS                  |
| Build Tool            | Vite                          |
| Routing               | React Router                  |
| API Communication     | Axios                         |
| State Management      | React Context API             |
| Icons                 | Lucide React                  |
| Backend Language      | Java 21                       |
| Backend Framework     | Spring Boot                   |
| Microservices         | Spring Cloud                  |
| API Gateway           | Spring Cloud Gateway          |
| Service Communication | OpenFeign                     |
| Security              | Spring Security               |
| Authentication        | JWT                           |
| Password Hashing      | BCrypt                        |
| Database              | MySQL                         |
| ORM                   | Spring Data JPA and Hibernate |
| Database Migration    | Flyway                        |
| Build Management      | Maven                         |
| API Documentation     | Swagger / OpenAPI             |
| API Testing           | Postman                       |
| Unit Testing          | JUnit and Mockito             |
| Version Control       | Git and GitHub                |
| Containerization      | Docker and Docker Compose     |
| CI/CD                 | GitHub Actions                |

Compatible framework versions shall be selected during project initialization.

---

# 15. Java Concepts and Design Patterns

The project shall demonstrate the following concepts where appropriate:

| Concept                | Project Application                       |
| ---------------------- | ----------------------------------------- |
| Classes and Objects    | User, Venue, Booking and Payment entities |
| Encapsulation          | Entity data and validation                |
| Abstraction            | Service interfaces                        |
| Polymorphism           | Pricing and payment strategies            |
| Collections            | Venue and booking data                    |
| Stream API             | Data processing and reports               |
| Lambda Expressions     | Filtering and sorting                     |
| Optional               | Handling missing records                  |
| Records                | Request and response DTOs                 |
| Sealed Interfaces      | Controlled domain state models            |
| Exception Handling     | Validation and booking conflicts          |
| BigDecimal             | Accurate financial calculations           |
| CompletableFuture      | Independent dashboard data retrieval      |
| Strategy Pattern       | Weekday, weekend and seasonal pricing     |
| Factory Pattern        | Event package creation                    |
| Builder Pattern        | Customized quotations                     |
| Dependency Injection   | Spring-managed components                 |
| Transaction Management | Consistent booking operations             |
| Concurrency Control    | Double booking prevention                 |

---

# 16. User Workflows

## 16.1 Customer Workflow

1. Visit the application.
2. Select an event category.
3. Enter location, date, capacity and budget.
4. Search suitable venues.
5. Compare venues.
6. View detailed venue information.
7. Optionally request an enquiry or site visit after authentication.
8. Log in or register before booking.
9. Select venue space and session.
10. Customize packages and additional services.
11. Review the quotation.
12. Reserve the required resources temporarily.
13. Complete simulated advance payment.
14. Receive booking confirmation.
15. Complete remaining payment.
16. Attend the event.
17. Submit a review after event completion.

## 16.2 Venue Owner Workflow

1. Register a business account.
2. Submit verification information.
3. Receive administrator approval.
4. Log in to the owner portal.
5. Register a venue.
6. Add individual spaces and facilities.
7. Add accommodation and maintenance information.
8. Configure supported events.
9. Configure packages, pricing and policies.
10. Upload photographs and documents.
11. Submit the venue for approval.
12. Manage availability.
13. Receive and manage reservations.
14. Respond to customer requests.
15. Mark eligible events as completed.
16. Monitor revenue and business performance.

## 16.3 Administrator Workflow

1. Log in using an administrator account.
2. Review pending owner registrations.
3. Approve or reject owner accounts.
4. Review submitted venue listings.
5. Approve or reject venue listings.
6. Manage users and categories.
7. Monitor reservations and payments.
8. Moderate reviews and complaints.
9. View platform analytics.

---

# 17. Booking and Payment Lifecycle

## 17.1 Booking States

- INITIATED
- HELD
- CONFIRMED
- COMPLETED
- CANCELLED
- EXPIRED

## 17.2 Payment States

- PENDING
- FAILED
- PARTIALLY_PAID
- PAID
- PARTIALLY_REFUNDED
- REFUNDED

Booking and payment states shall be maintained separately.

A confirmed booking may have a pending balance. A completed booking shall represent an event that has actually been completed.

State transitions shall be validated by the backend.

---

# 18. Constraints and Limitations

- Initial payment processing shall be simulated.
- The initial recommendation system shall use rule-based filtering rather than trained AI models.
- Maintenance information may be owner-reported.
- Verification shall not imply independent physical inspection unless such inspection has occurred.
- The project shall initially use predefined booking sessions.
- The initial application shall focus on responsive web access.
- A separate native mobile application is outside the initial scope.
- Real-time email and SMS delivery may be deferred.
- Real payment gateway integration is outside the core project scope.
- Deployment shall depend on available infrastructure and verified development tools.

---

# 19. Acceptance Criteria

| ID    | Scenario                                                 | Expected Result                                 |
| ----- | -------------------------------------------------------- | ----------------------------------------------- |
| AC-01 | Register a valid customer                                | Customer account is created                     |
| AC-02 | Register with duplicate email                            | Registration is rejected                        |
| AC-03 | Login with valid credentials                             | Correct role-based dashboard is accessible      |
| AC-04 | Customer attempts owner-only operation                   | Access is denied                                |
| AC-05 | Owner modifies another owner's venue                     | Access is denied                                |
| AC-06 | Unapproved owner attempts publication                    | Publication is prevented                        |
| AC-07 | Admin approves a valid venue                             | Approved active venue becomes searchable        |
| AC-08 | Search for a specific event type                         | Matching venues are returned                    |
| AC-09 | Search for a small luxury venue                          | Capacity and luxury filters work independently  |
| AC-10 | Guest count exceeds capacity                             | Booking is rejected                             |
| AC-11 | Owner adds multiple halls                                | Spaces are stored and displayed correctly       |
| AC-12 | Owner adds maintenance record                            | Maintenance history is preserved                |
| AC-13 | Book an available morning session                        | Reservation succeeds                            |
| AC-14 | Book an already reserved session                         | Conflicting reservation is rejected             |
| AC-15 | Two customers book the same slot concurrently            | Only one active reservation succeeds            |
| AC-16 | Book a full-day session                                  | Both atomic sessions are reserved               |
| AC-17 | Book the entire property                                 | All included spaces are reserved                |
| AC-18 | Reservation hold expires                                 | Reserved resources are released                 |
| AC-19 | Customize an event package                               | Correct itemized quotation is generated         |
| AC-20 | Complete valid simulated advance payment                 | Booking is confirmed                            |
| AC-21 | Payment fails                                            | Booking is not incorrectly confirmed            |
| AC-22 | Submit duplicate payment request                         | Duplicate successful transaction is prevented   |
| AC-23 | Complete remaining balance payment                       | Outstanding balance is updated correctly        |
| AC-24 | Cancel an eligible booking                               | Cancellation and applicable refund are recorded |
| AC-25 | Request an unavailable rescheduling date                 | Original valid booking is preserved             |
| AC-26 | Submit a site visit request                              | Owner can review the request                    |
| AC-27 | Review an incomplete booking                             | Review is rejected                              |
| AC-28 | Review a completed booking                               | Valid review is accepted                        |
| AC-29 | Generate owner revenue report                            | Accurate collected revenue is displayed         |
| AC-30 | Access application from mobile                           | Responsive layout is displayed                  |
| AC-31 | Search under defined performance conditions              | Search response meets the documented target     |
| AC-32 | Access private verification documents without permission | Access is denied                                |

---

# 20. Project Implementation Roadmap

## Phase 1: Development Environment Setup

- Configure Java 21.
- Configure MySQL.
- Verify Git, Node.js and npm.
- Configure VS Code and IntelliJ.
- Install Postman.
- Configure Maven.

## Phase 2: Requirement Analysis

- Finalize project scope.
- Define user roles.
- Finalize the application sitemap.
- Prepare and review the SRS.

## Phase 3: UI/UX Design

- Finalize branding.
- Select colours and typography.
- Design user workflows.
- Create wireframes.
- Create responsive Figma designs.

## Phase 4: System Architecture

- Define microservice responsibilities.
- Define API communication.
- Prepare architecture diagrams.

## Phase 5: Database Design

- Identify entities.
- Define relationships.
- Create ER diagrams.
- Apply normalization.
- Define constraints and indexes.
- Prepare database schemas and migrations.

## Phase 6: Project Initialization

- Create project folders.
- Initialize Spring Boot services.
- Configure database connections.
- Configure API Gateway.
- Configure API documentation.

## Phase 7: Authentication and Authorization

- Implement registration.
- Implement login.
- Implement password hashing.
- Implement JWT authentication.
- Implement role-based permissions.
- Implement administrator and owner approval foundation.

## Phase 8: Venue and Space Management

- Implement event and venue categories.
- Implement venue CRUD.
- Implement space management.
- Implement facilities and accommodation.
- Implement venue publication approval.

## Phase 9: Maintenance, Packages and Pricing

- Implement maintenance history.
- Implement packages.
- Implement additional services.
- Implement pricing strategies.
- Implement venue policies.

## Phase 10: Search and Availability

- Implement venue search.
- Implement filters.
- Implement rule-based recommendations.
- Implement availability management.
- Implement shared resource validation.

## Phase 11: Booking and Quotation

- Implement reservation holds.
- Implement quotation calculations.
- Implement booking confirmation logic.
- Implement concurrency control.

## Phase 12: Payment and Cancellation

- Implement simulated advance payments.
- Implement balance payments.
- Implement cancellation.
- Implement simulated refunds.
- Implement rescheduling.

## Phase 13: Additional Backend Features

- Implement enquiries.
- Implement site visits.
- Implement custom quotations.
- Implement wishlist and comparison.
- Implement reviews.
- Implement notifications.
- Implement reports.

## Phase 14: React Frontend Foundation

- Initialize React and TypeScript.
- Configure Tailwind CSS.
- Configure routing.
- Create reusable components.
- Configure API communication.

## Phase 15: Public Website and Authentication UI

- Implement public pages.
- Implement search and venue details.
- Implement authentication forms.
- Integrate backend APIs.

## Phase 16: Customer Portal

- Implement customer dashboard.
- Implement booking customization.
- Implement checkout.
- Implement booking management.
- Implement customer requests and reviews.

## Phase 17: Venue Owner Portal

- Implement owner dashboard.
- Implement venue registration.
- Implement pricing and availability management.
- Implement maintenance management.
- Implement booking and revenue management.

## Phase 18: Administrator Portal

- Implement administrator dashboard.
- Implement user management.
- Implement approval workflows.
- Implement platform monitoring.

## Phase 19: Testing and Optimization

- Perform unit testing.
- Perform integration testing.
- Perform security testing.
- Perform concurrent booking testing.
- Perform responsive UI testing.
- Verify performance requirements.
- Resolve identified defects.

## Phase 20: Deployment and Documentation

- Verify Docker Engine.
- Configure Dockerfiles.
- Configure Docker Compose.
- Configure CI/CD.
- Prepare final project documentation.
- Prepare demonstration and presentation.

---

# 21. Development Release Priorities

## Release 1: Core Working Application

- Authentication and authorization.
- Basic owner and venue approval.
- Event and venue categories.
- Venue and individual space management.
- Infrastructure and accommodation.
- Basic maintenance information.
- Search and filtering.
- Packages and additional services.
- Availability management.
- Double booking prevention.
- Booking and simulated payments.
- Cancellation.
- Basic dashboards.

## Release 2: Complete Smart Platform

- Smart venue recommendations.
- Detailed maintenance history.
- Venue comparison.
- Wishlist.
- Advanced package customization.
- Custom quotations.
- Site visit appointments.
- Detailed reviews.
- Seasonal pricing.
- Notifications.
- Advanced reports.
- Complete administration portal.

## Release 3: Optional Future Enhancements

- Tamil and English language switching.
- AI-based venue recommendations.
- Interactive floor plans.
- 360-degree venue tours.
- Advanced event budget planning.
- Flexible date recommendations.
- Real payment gateway integration.
- Email and SMS notifications.
- Native mobile application.

---

# 22. Expected Project Deliverables

- Software Requirements Specification.
- Application sitemap.
- User workflow diagrams.
- Figma UI/UX designs.
- System architecture diagram.
- Entity Relationship Diagram.
- Database schema and migration scripts.
- Java Spring Boot microservices.
- API Gateway.
- React frontend application.
- REST API documentation.
- Postman API collections.
- Test cases and testing report.
- Docker configuration.
- GitHub repository.
- Project README.
- Final project report.
- Project demonstration.

---

# 23. Conclusion

Mangala Venues aims to simplify event venue discovery and booking through a centralized, secure and customizable platform.

The application combines traditional celebration requirements with modern venue management, transparent infrastructure information, flexible pricing, maintenance records and reliable reservation management.

The project demonstrates practical Java Full Stack development through React, Spring Boot, microservices, MySQL, REST APIs, authentication, database transactions, design patterns and software testing.

Development shall proceed incrementally, with each module implemented, tested and verified before progressing to dependent functionality.

---

# 24. Document Revision History

| Version | Date             | Author      | Description                                                  |
| ------- | ---------------- | ----------- | ------------------------------------------------------------ |
| 1.0     |  December 2026 | Sudarsana M | Initial requirements baseline with optimized 32-page sitemap |

**End of Software Requirements Specification**
