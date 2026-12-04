
## Section A 

1. Electronics buyer: “I need a list of every product in the Electronics category.”

db.products.find({ category: "Electronics" })

2. Customer support: “A customer is on the phone asking about the Yoga Mat. Pull up its full details.”

db.products.findOne({ name: "Yoga Mat" })

3. Marketing: “We are printing a price list. Show only the name and price of every product, without the internal _id.”

db.products.find({}, { name: 1, price: 1, _id: 0 })

4. Finance: “We want to review our premium range. Show all products priced above $50.”

db.products.find({ price: { $gt: 50 }  })

5. Warehouse manager: “Send me a low-stock alert: every product with fewer than 50 units in stock.”

db.products.find({ stock: { $lt: 50 }  })

6. Kitchen category manager: “We are planning a budget kitchen promotion. Find Kitchen products priced under $40.”

db.products.find({ category: "Kitchen", price: { $lt: 40 } })

## Section B

1. West Coast team: “We handle California customers. List every order being shipped to California (CA).”

db.orders.find({ "shippingAddress.state": "NY" })

2. Customer service: “Show all orders that have already been delivered.”

db.orders.find({ status: "Shipped" })

3. Accounting: “We are reconciling our PayPal account. List all orders paid with PayPal.”

db.orders.find({ paymentMethod: "PayPal" })

4. Southern warehouse: “We ship to Texas (TX) and Florida (FL). List the orders going to either state.”

db.orders.find({ "shippingAddress.state": { $in: \["TX", "FL"\] } })

5. Operations: “Build a priority list: orders that are still Pending, or orders with a total over $100.”

db.orders.find({ $or: \[ { status: "Pending" }, { total: { $gt: 100 } } \] })

6. Store manager: “How many orders had a quantity of 2 or more? I just need the number.”

db.orders.find({ quantity: { $gte: 2 } }).count()

## Section C

1. Summer campaign team: “Find every product tagged as outdoor.”

db.products.find({ tags: "outdoor"  })

2. Coffee promotion: “Find products tagged as both coffee and appliance.”

db.products.find({ tags: { $all: \["coffee", "appliance"\] } })

3. Web team: “Our homepage banner shows our single most expensive product. Which one is it?”

db.products.find().sort({ price: -1 }).limit(1)

4. Shipping team: “List each US state we have shipped orders to. Show each state only once.”

db.orders.distinct("shippingAddress.state")

## Section D

1. (2 marks) New product launch: “Add our new Desk Lamp to the catalog: productId P120, category Home, brand BrightLite, price $29.99, 40 in stock, tag lighting, rating 4.3, not on sale. Then tell me how many products we have now.”

db.products.insertOne({ productId: "P120", name: "Desk Lamp", category: "Home", brand: "BrightLite", price: 29.99, stock: 40, tags: \["lighting"\], rating: 4.3, onSale: false })

db.products.countDocuments()

2. (1 mark) Price drop: “The Desk Lamp is now on sale for $24.99. Update its price.”

db.products.updateOne({ name: "Desk Lamp" }, { $set: { price: 24.99 } } )

3. (1 mark) New tag: “Add the tag office to the Desk Lamp so it shows up in office searches.”

db.products.updateOne({ name: "Desk Lamp" }, { $addToSet: { tags: "office" }  } )

4. (1 mark) Sale recorded: “We just sold 5 Desk Lamps. Reduce its stock by 5. What is the stock now?”

db.products.updateOne({ name: "Desk Lamp" }, { $inc: { stock: -5 }  } )
db.products.find({ name: "Desk Lamp" }, { \_id: 0, stock: 1 })

5. (1 mark) Discontinued: “The supplier stopped making the Desk Lamp. Remove P120 from the catalog. How many products are left?”

db.products.deleteOne({ productId: "P120" })
db.products.countDocuments()

6. (2 marks) Free shipping promotion: “All Sports products now ship free. Mark every Sports product with freeShipping set to true. How many products changed?”

db.products.updateMany({ category: "Sports" }, { $set: { freeShipping: true } })
3 documents were modified

7. (2 marks) Data quality check: “A new team member tried to add product P121, a Phone Case in Electronics, with a price of −$5 and 10 in stock. Write that insert, run it, and explain what MongoDB did and why.”

There was a MongoServerError saying the document failed validation because the "price" field has a minimum value of 0. Attempting to insert a document with price = -5 isn't allowed. 

## Section E

1. Electronics buyer: “How many products do we sell in the Electronics category?”

db.products.find({ category: "Electronics" }).count()
It's 3

2. Marketing: “Show our products from highest rated to lowest, with only the name and rating.”

db.products.find({}, { _id: 0, name: 1, rating: 1 }).sort({ rating: -1 })

3. Budget shoppers page: “Show our 3 cheapest products, with only the name and price.”

db.products.find({}, { \_id: 0, name: 1, price: 1 }).sort({ price: 1 }).limit(3)

It's "Water Bottle", "USB-C Charger", and "Yoga Mat"

4. Operations director: “Give me a report of how many orders are in each status (Pending, Shipped, Delivered, Cancelled), most common first.”

~~~javascript
db.orders.aggregate([
      {
		  $group: {
				  _id: { status: "$status" },
				  status: { $first: "$status" },
				  numOrders: { $count: {} }
		  }
      },
      {
		  $project: {
				  _id: 0,
				  status: 1,
				  numOrders: 1
		  }
      },
      {
		  $sort: { numOrders: -1 }
      }
])
~~~

From most to least common:

Delivered, Shipped, Pending, Cancelled