import SwiftUI

/// A placeholder "photo" for the informative-images gallery. A real photo would
/// carry the same meaning its caption describes.
private struct Photo: Identifiable {
    let id = UUID()
    let symbol: String
    let caption: String
}

private let galleryPhotos: [Photo] = [
    Photo(symbol: "sunset.fill", caption: "Beach at sunset"),
    Photo(symbol: "mountain.2.fill", caption: "Mountain trail at dawn"),
    Photo(symbol: "building.2.fill", caption: "City skyline at night"),
    Photo(symbol: "leaf.fill", caption: "Forest in autumn")
]

// MARK: - Accessible

/// Each informative image gets a meaningful label describing what it shows, so
/// VoiceOver users get the same content as everyone else.
struct InformativeImageAccessible: View {
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                ForEach(galleryPhotos) { photo in
                    Image(systemName: photo.symbol)
                        .resizable()
                        .scaledToFit()
                        .frame(height: 90)
                        .frame(maxWidth: .infinity)
                        .foregroundStyle(.tint)
                        .background(.quaternary, in: .rect(cornerRadius: 12))
                        .accessibilityLabel(photo.caption)
                }
            }
            .padding()
        }
    }
}

// MARK: - Inaccessible

/// The same gallery with no labels, so every meaningful image is announced as a
/// bare "image" — the content these pictures carry is lost to VoiceOver.
struct InformativeImageInaccessible: View {
    var body: some View {
        ScrollView {
            VStack(spacing: 16) {
                // ⚠️ Informative images with no accessibilityLabel. VoiceOver
                //    reads only "image", so the user never learns what each one
                //    shows. (This is the opposite of the Decorative images case:
                //    there you HIDE the image; here you must DESCRIBE it.)
                ForEach(galleryPhotos) { photo in
                    Image(systemName: photo.symbol)
                        .resizable()
                        .scaledToFit()
                        .frame(height: 90)
                        .frame(maxWidth: .infinity)
                        .foregroundStyle(.secondary)
                        .background(.quaternary, in: .rect(cornerRadius: 12))
                }
            }
            .padding()
        }
    }
}
