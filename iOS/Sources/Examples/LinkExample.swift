import SwiftUI

// MARK: - Accessible

/// Real links: markdown links inside `Text` plus an explicit `Link`. Both are
/// focusable elements with the link trait and appear in the Links rotor.
struct LinkAccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("By continuing you agree to our [Terms of Service](https://example.com/terms) and [Privacy Policy](https://example.com/privacy).")

            Link("Open Privacy Policy", destination: URL(string: "https://example.com/privacy")!)
                .buttonStyle(.borderedProminent)

            Text("With VoiceOver, each link is its own element — try the Links rotor.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// "Links" that are just coloured text inside a paragraph with a single tap
/// gesture — unreachable by VoiceOver and ambiguous to tap.
struct LinkInaccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            // ⚠️ The coloured words look like links but have no link trait and
            //    can't be focused separately. The onTapGesture covers the whole
            //    paragraph, so it can't even tell which "link" was tapped.
            Text("By continuing you agree to our \(Text("Terms of Service").foregroundStyle(.blue)) and \(Text("Privacy Policy").foregroundStyle(.blue)).")
                .onTapGesture { }
        }
        .padding()
    }
}
