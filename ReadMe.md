The flow of the service will be like:-

1.Listen to any event on queue(order placed/payment failed).
2.Look out for user's preferences.
3.Prepare the message.
4.Send the message on email /phone_no according to event priority.
5.Log status on db.

WORKFLOW:-

1.Application Layer (Order Service)
->Generates events(like "Order Placed", "Order Shipped").
->Publishes them to a queue/topic.

2.Message Broker(Kafka)
->Decouples producers (order system) from consumers.
->Helps with Scalability

3.Notification Service (Our Service)
->Listens to events.
->Determines what notifications to send.
->Supports email,SMS etc.

4.Channel Handlers
->Integrations with external providers(Sengrid for email).

5.User Preferences
->Store user preferences

-------------------------------------------------------------------------------
DAY1
Entities
1.Users(ID,name,email,phone_No,NotificationPrefernce)
2.Notification(id,type,content,channel,userid,status,createdAt,sentAt)-------##sent to user
3.Event(eventId,eventType,Payload,createdAt) ---------##trigger received by our service
