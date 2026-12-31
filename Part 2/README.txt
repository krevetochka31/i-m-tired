====Inheritance====
Relationship: is-a
Meaning: A child class extends a parent class
Object creation: One child object is created, and it includes the parent's part
Lifetime: The parent and child parts form one object
Example: EBook extends Book

====Composition====
Relationship: has-a
Meaning: A class owns its part
Object creation: The owner class creates the part itself
Lifetime: The part depends on the owner
Example: Library creates its own Shelf

====Aggregation====
Relationship: has-a
Meaning: A class uses an object that exists independently
Object creation: The object is created outside and passed in
Lifetime: The part can exist without the owner
Example: Library receives a Reader through its constructor