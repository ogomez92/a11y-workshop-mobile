import SwiftUI

// MARK: - Accessible

/// Deletion is available as a visible button (works for touch, VoiceOver,
/// Switch Control, keyboard) and via swipe, which is also exposed to the
/// VoiceOver Actions rotor.
struct GestureOnlyAccessible: View {
    @State private var items = ["Quarterly report", "Invoice #1042", "Holiday photo"]

    var body: some View {
        List {
            ForEach(items, id: \.self) { item in
                HStack {
                    Text(item)
                    Spacer()
                    Button("Delete", systemImage: "trash", role: .destructive) {
                        delete(item)
                    }
                    .labelStyle(.iconOnly)
                    .buttonStyle(.borderless)
                    .foregroundStyle(.red)
                }
                .swipeActions {
                    Button("Delete", role: .destructive) { delete(item) }
                }
            }
        }
    }

    private func delete(_ item: String) {
        items.removeAll { $0 == item }
    }
}

// MARK: - Inaccessible

/// The only way to delete is a long-press — invisible, undiscoverable, and out
/// of reach for users who can't perform the gesture.
struct GestureOnlyInaccessible: View {
    @State private var items = ["Quarterly report", "Invoice #1042", "Holiday photo"]

    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("Long-press an item to delete it.")
                .font(.footnote)
                .foregroundStyle(.secondary)

            // ⚠️ The delete action is hidden behind a long-press with no visible
            //    control. Motor-impaired and Switch Control users can't reach
            //    it, and VoiceOver users get no hint it exists.
            ForEach(items, id: \.self) { item in
                Text(item)
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .padding()
                    .background(.quaternary, in: .rect(cornerRadius: 12))
                    .onLongPressGesture { delete(item) }
            }
            Spacer()
        }
        .padding()
    }

    private func delete(_ item: String) {
        items.removeAll { $0 == item }
    }
}
