# Stage 1

## Notification System REST API Design

### 1. Get All Notifications

**Endpoint**

```http
GET /notifications
```

**Headers**

```json
Authorization: Bearer token
```

**Response**

```json
{
  "notifications": [
    {
      "id": "101",
      "type": "Placement",
      "message": "TCS Hiring Drive",
      "isRead": false,
      "createdAt": "2026-05-06T10:00:00"
    }
  ]
}
```

---

### 2. Get Unread Notifications

**Endpoint**

```http
GET /notifications/unread
```

**Response**

```json
{
  "count": 5,
  "notifications": []
}
```

---

### 3. Mark Notification as Read

**Endpoint**

```http
PUT /notifications/{id}/read
```

**Response**

```json
{
  "message": "Notification marked as read"
}
```

---

### 4. Send Notification

**Endpoint**

```http
POST /notifications/send
```

**Request Body**

```json
{
  "type": "Placement",
  "message": "Infosys Hiring",
  "studentIds": [1,2,3]
}
```

**Response**

```json
{
  "message": "Notifications sent successfully"
}
```

---

### Real Time Notification Mechanism

WebSocket can be used for real-time notifications.

Flow:

1. Student logs into application
2. Frontend connects to WebSocket server
3. Backend pushes notification instantly
4. Student receives notification without page refresh

Benefits:

* Real-time updates
* Better user experience
* Reduced repeated API calls

---

# Stage 2

## Database Choice

I would choose PostgreSQL because I am more comfortable with relational databases and it is reliable for structured notification data.

Reasons:

* Structured relational data
* Better indexing support
* ACID properties
* Reliable for large notification systems
* Good query performance

---

## Database Schema

### students table

| Column       | Type    |
| ------------ | ------- |
| student_id   | BIGINT  |
| student_name | VARCHAR |
| email        | VARCHAR |

---

### notifications table

| Column            | Type      |
| ----------------- | --------- |
| notification_id   | BIGINT    |
| student_id        | BIGINT    |
| notification_type | VARCHAR   |
| message           | TEXT      |
| is_read           | BOOLEAN   |
| created_at        | TIMESTAMP |

---

## Problems When Data Increases

Possible problems:

* Slow queries
* High DB load
* Increased response time
* Large storage usage

---

## Solutions

### 1. Indexing

Add indexes on:

* student_id
* created_at
* notification_type

---

### 2. Pagination

Load notifications in smaller batches.

Example:

```sql
SELECT * FROM notifications
LIMIT 20 OFFSET 0;
```

---

### 3. Caching

Frequently accessed notifications can be cached using Redis.

---

## Sample Query

### Get unread notifications

```sql
SELECT *
FROM notifications
WHERE student_id = 101
AND is_read = false;
```

---

# Stage 3

## Slow Query Analysis

Query:

```sql
SELECT * FROM notifications
WHERE studentID = 1042 AND isRead = false
ORDER BY createdAt DESC;
```

---

## Why Query Is Slow

In my opinion, the main reason is that the database has become very large and the query is checking many rows before returning the result.

Reasons:

* Full table scan
* No proper indexes
* Large notification table
* Sorting large data repeatedly

---

## Improvements

Create composite index:

```sql
CREATE INDEX idx_notifications
ON notifications(studentID, isRead, createdAt DESC);
```

This improves:

* filtering
* sorting
* retrieval speed

Time complexity becomes much better compared to full table scanning.

---

## Should We Add Indexes On Every Column?

No.

Too many indexes cause:

* increased storage
* slower inserts
* slower updates
* higher maintenance cost

Indexes should only be added for frequently queried columns.

---

## Placement Notification Query

```sql
SELECT DISTINCT studentID
FROM notifications
WHERE notificationType = 'Placement'
AND createdAt >= NOW() - INTERVAL '7 days';
```

---

# Stage 4

## Problem

Here, notifications are fetched whenever the page loads.

This creates:

* high DB load
* slow response time
* poor user experience

---

## Solutions

### 1. Caching

Unread notifications can be cached using Redis.

Benefits:

* faster response
* reduced DB load

Tradeoff:

* cache consistency management required

---

### 2. WebSockets

Push notifications directly to frontend.

Benefits:

* real-time updates
* avoids repeated API polling

Tradeoff:

* more complex implementation

---

### 3. Pagination

Load notifications in pages.

Benefits:

* lower payload size
* faster API response

Tradeoff:

* frontend needs page handling

---

# Stage 5

## Problems In Existing Implementation

Problems:

* sequential processing is slow
* email failure affects entire process
* no retry mechanism
* poor scalability
* system can crash under high load

---

## Better Solution

A better approach would be to process notifications asynchronously instead of doing everything one by one.

Use:

* Message Queue (RabbitMQ/Kafka)
* Asynchronous processing
* Retry mechanism

---

## Revised Pseudocode

```text
function notify_all(student_ids, message):

    for each student_id:
        push_to_queue(student_id, message)

worker_process():

    while queue not empty:

        data = get_from_queue()

        try:
            save_to_db(data)
            send_email(data)
            push_to_app(data)

        catch exception:
            retry_operation(data)
```

---

## Should DB Save And Email Happen Together?

No.

Reason:

* email API may fail
* DB save should still succeed
* asynchronous processing improves reliability

---

# Stage 6

## Approach

For the priority inbox feature, notifications can be ranked based on:

* notification type weight
* recency

Priority order:

1. Placement
2. Result
3. Event

---

## Efficient Top 10 Maintenance

Use a Min Heap / Priority Queue.

Benefits:

* efficient insertion
* fast retrieval
* maintains top notifications dynamically

Time Complexity:

* insertion: O(log n)
* retrieval: O(1)

---

## Logic

1. Assign weight to each type
2. Calculate score
3. Insert into priority queue
4. Keep only top 10 notifications
