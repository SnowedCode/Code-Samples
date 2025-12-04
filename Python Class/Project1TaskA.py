import random
import time




correct = False

while True:
    NumGuess = 50
    NumGuess_lower = 1
    NumGuess_upper = 100.
    Tries = 1
#1 to 1 This is the guessing section of the code
    print("Please take 5 seconds to think of a number between 1 and 100")#Asks the user to think of a number
    time.sleep(5)
    print("I am now going to start guessing your Number")
    while not correct:
        if NumGuess_upper - NumGuess_lower >= 2: #Checks if the upper and lower limits for the guesses have at least 1 number in between
            print("Is your Number '>', '<', or '=' to", NumGuess)
            DifSign = str(input()) #Asks where Users number is compared to computers guess
            if DifSign == ">":
                Tries += 1
                NumGuess_lower = NumGuess 
                NumGuess = random.randint(int(NumGuess_lower), int(NumGuess_upper))
                #If the guess is lower than users it sets the guess as the new lower limit
            elif DifSign == "<":
                Tries += 1
                NumGuess_upper = NumGuess
                NumGuess = random.randint(int(NumGuess_lower), int(NumGuess_upper))
                #If the guess is higher than users it sets the guess as the new upper limit
            elif DifSign == "=":
                print("YAY!! \n I guessed it correctly in ", Tries, " tries")
                correct = True
            else:
                print("That is not a valid sign, please try again")
        else:
            print("Your Numbers are inconsistent, Good Day!")
            exit()
#1 to 1
#2 Asks if the user would like to attempt again
    retry_input = str(input("Would you like to play again? Y or N \n"))
    while retry_input.lower() != "y" and retry_input.lower() != "n":
        retry_input = str(input("Please only enter a Y for yes or N for No \n"))
    if retry_input.lower() == "y":
        print("Okay, restarting the game\n Please Wait")
        time.sleep(2)
        correct = False
    elif retry_input.lower() == "n":
        print("Okay, have a good day.")
        exit()