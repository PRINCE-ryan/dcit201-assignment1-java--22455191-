# dcit201-assignment1-java--22455191-

Acheampong Pirnce Ryan
22455191
https://github.com/PRINCE-ryan/dcit201-assignment1-java--22455191-.git

QUESTION 1:

1. Why There Is No setBalance() Method
The MoMoWallet class does not have a setBalance() method because the wallet balance should not be changed directly by users or other classes.

Instead, the balance can only be modified through controlled methods such as:

deposit() – adds money to the wallet.
withdraw() – removes money from the wallet after checking the PIN, balance and daily withdrawal limit.
transfer() – sends money from one wallet to another.
This helps protect the wallet balance and ensures that all transactions follow the required rules.

2. Why There Is No getPin() Method
The class does not have a getPin() method because the PIN is private and confidential information.

Providing a getter would allow other classes to retrieve the wallet owner's PIN. This could expose the PIN to unauthorized people and compromise the security of the wallet.

The PIN can only be used internally to verify withdrawals and change the existing PIN through the changePin() method.

3. What Could Go Wrong If Balance Were Public?
If the balance variable were public, any other class could access and modify it directly without using the approved wallet methods.


