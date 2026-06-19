import SwiftUI

/// Server status, used by the colour example.
private enum ServerStatus {
    case online, degraded, offline

    var text: String {
        switch self {
        case .online: "Online"
        case .degraded: "Degraded"
        case .offline: "Offline"
        }
    }

    var symbol: String {
        switch self {
        case .online: "checkmark.circle.fill"
        case .degraded: "exclamationmark.triangle.fill"
        case .offline: "xmark.circle.fill"
        }
    }

    var color: Color {
        switch self {
        case .online: .green
        case .degraded: .yellow
        case .offline: .red
        }
    }
}

// MARK: - Accessible

/// Status conveyed by text + a distinct icon shape, with colour as a bonus.
struct ColorOnlyAccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            StatusRow(name: "Production", status: .online)
            StatusRow(name: "Staging", status: .degraded)
            StatusRow(name: "Backup", status: .offline)
        }
        .padding()
    }
}

private struct StatusRow: View {
    let name: String
    let status: ServerStatus

    var body: some View {
        Label {
            Text("\(name): \(status.text)")
        } icon: {
            Image(systemName: status.symbol)
                .foregroundStyle(status.color)
        }
        .font(.title3)
    }
}

// MARK: - Inaccessible

/// Status shown only by the colour of a dot — meaningless to VoiceOver and to
/// colour-blind users.
struct ColorOnlyInaccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            ColorDotRow(name: "Production", color: .green)
            ColorDotRow(name: "Staging", color: .yellow)
            ColorDotRow(name: "Backup", color: .red)
        }
        .padding()
    }
}

private struct ColorDotRow: View {
    let name: String
    let color: Color

    var body: some View {
        HStack {
            // ⚠️ The only thing distinguishing the rows is the colour, which
            //    VoiceOver never speaks.
            Circle()
                .fill(color)
                .frame(width: 18, height: 18)
            Text(name)
        }
        .font(.title3)
    }
}
