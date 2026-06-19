import SwiftUI

/// A short video clip used by the media list example.
private struct Clip: Identifiable {
    let id = UUID()
    let title: String
    let duration: String
}

private let sampleClips: [Clip] = [
    Clip(title: "Welcome & setup", duration: "2:13"),
    Clip(title: "Your first layout", duration: "5:48"),
    Clip(title: "Working with state", duration: "7:02"),
    Clip(title: "Navigation basics", duration: "4:31"),
    Clip(title: "Accessibility deep dive", duration: "9:17"),
    Clip(title: "Shipping your app", duration: "3:55")
]

// MARK: - Accessible

/// A scrollable list of clips, each a labelled, hinted play button.
struct MediaListAccessible: View {
    var body: some View {
        ScrollView {
            VStack(spacing: 12) {
                ForEach(sampleClips) { clip in
                    Button { } label: {
                        HStack {
                            Image(systemName: "play.rectangle.fill")
                                .font(.largeTitle)
                                .foregroundStyle(.tint)
                            VStack(alignment: .leading) {
                                Text(clip.title)
                                Text(clip.duration)
                                    .font(.caption)
                                    .foregroundStyle(.secondary)
                            }
                            Spacer()
                        }
                        .padding()
                        .background(.quaternary, in: .rect(cornerRadius: 12))
                    }
                    .buttonStyle(.plain)
                    .accessibilityLabel("\(clip.title), \(clip.duration)")
                    .accessibilityHint("Plays the video")
                }
            }
            .padding()
        }
    }
}

// MARK: - Inaccessible

/// The classic "tap to play, tap to play, tap to play…" wall of identical,
/// unlabelled thumbnails.
struct MediaListInaccessible: View {
    var body: some View {
        ScrollView {
            VStack(spacing: 12) {
                // ⚠️ Eight identical, unlabelled images. VoiceOver reads
                //    "image" eight times. Taps are onTapGestures, so there is
                //    no button trait and no hint.
                ForEach(0..<8) { _ in
                    Image(systemName: "play.rectangle.fill")
                        .resizable()
                        .scaledToFit()
                        .frame(height: 110)
                        .foregroundStyle(.secondary)
                        .frame(maxWidth: .infinity)
                        .background(.quaternary, in: .rect(cornerRadius: 12))
                        .onTapGesture { }
                }
            }
            .padding()
        }
    }
}
