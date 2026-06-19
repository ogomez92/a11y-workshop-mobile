import SwiftUI

// MARK: - Accessible

/// A sign-up form where every control is labelled and exposes its state.
struct FormAccessible: View {
    @State private var email = ""
    @State private var password = ""
    @State private var accepted = false
    @State private var showConfirmation = false

    var body: some View {
        Form {
            Section("Account") {
                TextField("Email", text: $email)
                    .textContentType(.emailAddress)
                    .keyboardType(.emailAddress)
                    .textInputAutocapitalization(.never)
                    .accessibilityLabel("Email address")
                SecureField("Password", text: $password)
                    .textContentType(.newPassword)
                    .accessibilityLabel("Password")
            }

            Section {
                // Toggle announces its label and on/off value automatically,
                // and gives a comfortably large tap target.
                Toggle("I accept the terms and conditions", isOn: $accepted)
            }

            Section {
                Button("Submit") { showConfirmation = true }
                    .disabled(!accepted)
            }
        }
        .alert("Submitted", isPresented: $showConfirmation) {
            Button("OK", role: .cancel) { }
        }
    }
}

// MARK: - Inaccessible

/// The same form built so VoiceOver can barely use it.
struct FormInaccessible: View {
    @State private var email = ""
    @State private var password = ""
    @State private var accepted = false

    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 20) {
                // ⚠️ Placeholder-only fields: once the user types, there is no
                //    name left for VoiceOver to read.
                TextField("Email", text: $email)
                    .textFieldStyle(.roundedBorder)
                SecureField("Password", text: $password)
                    .textFieldStyle(.roundedBorder)

                // ⚠️ Custom checkbox: a tappable image with no label, no value,
                //    and no button trait. VoiceOver can't tell it's a checkbox
                //    or whether it's checked.
                HStack {
                    Image(systemName: accepted ? "checkmark.square.fill" : "square")
                        .font(.title2)
                        .onTapGesture { accepted.toggle() }
                    Text("I accept the terms and conditions")
                }

                // ⚠️ Icon-only submit with no label and no button trait.
                HStack {
                    Spacer()
                    Image(systemName: "paperplane.fill")
                        .font(.title)
                        .onTapGesture { }
                }
            }
            .padding()
        }
    }
}
