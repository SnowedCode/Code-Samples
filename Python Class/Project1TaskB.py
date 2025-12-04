import random
import time



Alphabet = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z']
correct = False
def user_version(): # Catches user number input error
    print("What should type of guessing should I do \n'1' for 1-100,\n'2' for A-Z")
    while True:
        user_in = input()
        try:
            user_in = int(user_in)
            if user_in != 1 and user_in != 2:
                print("Please only enter '1' or '2'\n")
            else:
                return user_in
        except ValueError:
            print("Please enter a valid Number.\n")




while True:
#23 to 31 Resets the Variables every time the game is reset
    AlphaGuess = 12
    AlphaGuess_upper = 25
    AlphaGuess_lower = 0
    NumGuess = 50
    NumGuess_lower = 1
    NumGuess_upper = 100.
    Tries = 1


#36 This asks which version of guessing the user wants
    type_guess = user_version()
    if type_guess == 1:
#39 to 63 This is the number guessing section of the code
        print("Please take 5 seconds to think of a number between 1 and 100")#Asks the user to think of a number
        time.sleep(5)
        print("Okay, I am now going to start guessing your Number")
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
                else:#Catches user input error
                    print("That is not a valid sign, please try again")
            else:
                print("Your Numbers are inconsistent, Good Day!")
                exit()#Ends code if it determines that the user is lying
#65 to 90 This is the Character guessing section of the code
    else:
        print("Please think of a letter between A-Z,\nA being the lowest and Z being the highest")
        time.sleep(10)
        print("Okay, I am now going to start guessing your Character")
        while not correct:
            if AlphaGuess_upper - AlphaGuess_lower >= 2: #Checks if the upper and lower limits for the guesses have at least 1 character in between
                print("Is your Character '>', '<', or '=' to", Alphabet[AlphaGuess].upper())
                DifSign = str(input()) #Asks where Users character is compared to computers guess
                if DifSign == ">":
                    Tries += 1
                    AlphaGuess_lower = AlphaGuess
                    AlphaGuess = random.randint(int(AlphaGuess_lower), int(AlphaGuess_upper))
                    #If the guess is lower than users it sets the guess as the new lower limit
                elif DifSign == "<":
                    Tries += 1
                    AlphaGuess_upper = AlphaGuess
                    AlphaGuess = random.randint(int(AlphaGuess_lower), int(AlphaGuess_upper))
                    #If the guess is higher than users it sets the guess as the new upper limit
                elif DifSign == "=":
                    print("YAY!! \n I guessed it correctly in ", Tries, " tries")
                    correct = True
                else:#Catches user input error
                    print("That is not a valid sign, please try again")
            else:
                print("Your Characters are inconsistent, Good Day!")
                exit()#Ends code if it determines that the user is lying


#94 to 103 Asks if the user would like to attempt again
    retry_input = str(input("Would you like to play again? Y or N \n"))
    while retry_input.lower() != "y" and retry_input.lower() != "n":#Catches user input error
        retry_input = str(input("Please only enter a Y for yes or N for No \n"))
    if retry_input.lower() == "y":
        print("Okay, restarting the game\n Please Wait")
        time.sleep(2)
        correct = False
    elif retry_input.lower() == "n":
        print("Okay, have a good day.")
        exit()