import SwiftUI

// MARK: - Accessible

/// A sign-in form wired for keyboard and focus: the Return key moves to the next
/// field and finally submits, and each field offers the right keyboard.
struct KeyboardFocusAccessible: View {
    private enum Field { case email, password }

    @State private var email = ""
    @State private var password = ""
    @State private var showConfirmation = false
    @FocusState private var focus: Field?

    var body: some View {
        Form {
            Section("Sign in") {
                TextField("Email", text: $email)
                    .textContentType(.emailAddress)
                    .keyboardType(.emailAddress)
                    .textInputAutocapitalization(.never)
                    .submitLabel(.next)
                    .focused($focus, equals: .email)
                SecureField("Password", text: $password)
                    .textContentType(.password)
                    .submitLabel(.done)
                    .focused($focus, equals: .password)
            }

            Section {
                Button("Sign in") { showConfirmation = true }
            }
        }
        // One submit handler drives the whole flow: Return on Email jumps to
        // Password; Return on Password closes the keyboard and submits.
        .onSubmit {
            switch focus {
            case .email: focus = .password
            default:
                focus = nil
                showConfirmation = true
            }
        }
        .alert("Signed in", isPresented: $showConfirmation) {
            Button("OK", role: .cancel) { }
        }
    }
}

// MARK: - Inaccessible

/// The same fields with the wrong keyboard and no focus wiring, so there's no
/// way to flow from one field to the next without tapping each by hand.
struct KeyboardFocusInaccessible: View {
    @State private var email = ""
    @State private var password = ""

    var body: some View {
        Form {
            Section("Sign in") {
                // ⚠️ A default, autocapitalised keyboard for an email (no "@"
                //    key, no autofill), no submitLabel, and no focus wiring:
                //    Return does nothing useful and the order is left to chance.
                TextField("Email", text: $email)
                SecureField("Password", text: $password)
            }
        }
    }
}
