import SwiftUI

// MARK: - Accessible

/// Icon-only-looking toolbar where every button still carries a text label.
struct IconButtonAccessible: View {
    var body: some View {
        VStack(spacing: 24) {
            Text("Toolbar")
                .font(.headline)
                .accessibilityAddTraits(.isHeader)

            HStack(spacing: 32) {
                Button("Share", systemImage: "square.and.arrow.up") { }
                Button("Like", systemImage: "heart") { }
                Button("Bookmark", systemImage: "bookmark") { }
                Button("Delete", systemImage: "trash") { }
            }
            // Visually icon-only, but the labels stay for VoiceOver.
            .labelStyle(.iconOnly)
            .font(.title)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// The same toolbar as bare, label-less icons.
struct IconButtonInaccessible: View {
    var body: some View {
        VStack(spacing: 24) {
            Text("Toolbar")
                .font(.headline)

            // ⚠️ Icon-only with no labels and no button trait. VoiceOver
            //    announces nothing useful — every one is just "image".
            HStack(spacing: 32) {
                Image(systemName: "square.and.arrow.up").onTapGesture { }
                Image(systemName: "heart").onTapGesture { }
                Image(systemName: "bookmark").onTapGesture { }
                Image(systemName: "trash").onTapGesture { }
            }
            .font(.title)
        }
        .padding()
    }
}
