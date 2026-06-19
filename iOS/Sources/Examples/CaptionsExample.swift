import SwiftUI

// MARK: - Accessible

/// A media card that shows captions burned over the video, a visible captions
/// indicator, and a transcript link. (Static stand-in for a real `VideoPlayer`.)
struct CaptionsAccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            ZStack(alignment: .bottom) {
                RoundedRectangle(cornerRadius: 16)
                    .fill(.black)
                    .frame(height: 200)
                    .overlay {
                        Image(systemName: "play.circle.fill")
                            .font(.largeTitle)
                            .foregroundStyle(.white)
                    }
                // Caption track conveys the spoken content visually.
                Text("“Tap Settings to begin.”")
                    .font(.callout)
                    .foregroundStyle(.white)
                    .padding(8)
                    .background(.black.opacity(0.6), in: .rect(cornerRadius: 8))
                    .padding(8)
            }

            Label("Captions available", systemImage: "captions.bubble.fill")
            Link("Read full transcript", destination: URL(string: "https://example.com/transcript")!)

            Text("Spoken information is also available as captions and a transcript.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A video whose key information is spoken only — no captions, no transcript.
struct CaptionsInaccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            RoundedRectangle(cornerRadius: 16)
                .fill(.black)
                .frame(height: 200)
                .overlay {
                    Image(systemName: "play.circle.fill")
                        .font(.largeTitle)
                        .foregroundStyle(.white)
                }

            // ⚠️ The instructions are delivered by audio narration only. Deaf and
            //    hard-of-hearing users — and anyone without sound — get nothing.
            Text("Audio-only narration. No captions, no transcript.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
