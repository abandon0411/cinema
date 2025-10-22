# BCrypt Password Hashes

Generated using BCryptPasswordEncoder with strength 10

## Passwords:

### admin123
```
$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW
```

### 123456  
```
$2a$10$vI8aWBnW3fID.ZQ4/zo1G.q1lRps.9cGLcZEiGDMVr5yUP1KUOYTa
```

### password
```
$2a$10$Xl4QMMZQmXkPvVF6yDQZXOG4ICX6OfhS1zXPQUe0RL5gE7gGHNkKu
```

## Usage in data.sql:
Replace the password field with one of these hashes above.
Example:
```sql
INSERT INTO users (..., password, ...) VALUES (..., '$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW', ...);
```


