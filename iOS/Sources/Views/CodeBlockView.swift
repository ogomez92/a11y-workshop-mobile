import SwiftUI

/// A monospaced, horizontally-scrollable code block for explanation snippets.
///
/// Uses the `.footnote` text style with a monospaced design so the code still
/// respects Dynamic Type instead of a fixed point size.
struct CodeBlockView: View {
    let code: String

    var body: some View {
        ScrollView(.horizontal) {
            Text(code)
                .font(.system(.footnote, design: .monospaced))
                .textSelection(.enabled)
                .padding()
        }
        .scrollIndicators(.hidden)
        .background(.quaternary, in: .rect(cornerRadius: 12))
    }
}
