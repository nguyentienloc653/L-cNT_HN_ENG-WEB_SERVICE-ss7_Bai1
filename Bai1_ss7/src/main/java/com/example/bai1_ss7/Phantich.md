# Phân tích

Việc chèn code đo thời gian trực tiếp vào từng method vi phạm:

1. Single Responsibility Principle (SRP)
2. Cross-Cutting Concern
3. Code Tangling / Code Duplication

Business logic bị trộn với logging logic làm code khó bảo trì.

Giải pháp phù hợp là sử dụng Spring AOP với @Around Advice
để tách riêng logic đo hiệu năng ra khỏi service.