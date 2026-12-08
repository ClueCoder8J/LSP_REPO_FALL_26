The pattern used is the Strategy Pattern. PaymentStrategy is the strategy interface, while the payment classes are the concrete strategies. PaymentProcessor serves as the context which holds a currentStrategy.

I chose the Strategy pattern because the original processPayment used an if/else chain to pick between behaviors that differ only in the message they produce, which is the main problem the Strategy pattern solves.

The refactor improves on the original in these ways:
- Each payment behavior lives in its own class instead of one conditional block.
- Because the strategy is a field, setPaymentType() can change behavior without creating a new PaymentProcessor
- New payment types can be added without editing existing strategies or processPayment()
