# Imutabl

Java Swing project for OOP Lab Assignment 3. As instructed by Ms. Ayesha Khalid, this assignment covers the final semester project.

Group: Syed Noor Ul Hassan Bukhari and Meesum Ali

Under the supervision of Ms. Ayesha Khalid

OOP concepts covered:
- Interfaces
- Interface variables
- Multiple inheritance through interfaces
- Exception fundamentals
- Custom exceptions

## How to run

Import the folder as an existing Eclipse project, then run imutabl.Main.

## Features added in this update

Collect a post on sale
- Some posts are listed for sale as NFT posts with an ETH price, for example Poster 2.5 ETH, Margalla Sunset 0.05 ETH and Ink Study 0.02 ETH.
- The Collect button deducts the price from the buyer, pays the seller, moves ownership, records a Transaction in both wallets and notifies the seller.
- Collected posts appear in the COLLECTED section of the profile.
- `InsufficientBalanceException` is thrown when the balance is too low.
- `InvalidActionException` is thrown for your own post, an already collected post or a post that is not for sale.

Offers
- The Make offer button on other users' posts sends an offer. Seeded offers are waiting on the logged in user's posts at startup.
- The new Offers screen shows offers received (Accept or Decline) and offers made. Accepting adds the offer amount to the balance, moves ownership to the buyer, and records a Transaction and a notification.
- The Sell button lists your own post for sale.

Notifications
- Likes, replies, offers received, offer accepted, post collected and tips.
- Unread count, a badge in the sidebar, and Mark all as read.
- Some are seeded at startup and new ones are created by every action, for each account.

New classes
- Interfaces `Tradable` (`MIN_PRICE`, `MAX_OFFERS`) and `Repliable` (`MAX_REPLIES`, `MAX_REPLY_LENGTH`), both implemented by `Post`, which now uses multiple inheritance with five interfaces.
- Model: `Offer`, `Reply`.
- UI: `OffersScreen`, `OfferRow`.
