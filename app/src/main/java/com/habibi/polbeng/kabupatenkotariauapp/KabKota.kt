package com.habibi.polbeng.kabupatenkotariauapp

import android.os.Parcel
import android.os.Parcelable

data class KabKota(
    var gambar: Int = R.drawable.logo_default,
    var kabupaten_kota: String = "",
    var pusat_pemerintahan: String = "",
    var bupati_walikota: String = "",
    var luas_wilayah: Double = 0.0,
    var jumlah_penduduk: Int = 0,
    var jumlah_kecamatan: Int = 0,
    var jumlah_kelurahan: Int = 0,
    var jumlah_desa: Int = 0,
    var url_peta_wilayah: String = ""
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readDouble(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(gambar)
        parcel.writeString(kabupaten_kota)
        parcel.writeString(pusat_pemerintahan)
        parcel.writeString(bupati_walikota)
        parcel.writeDouble(luas_wilayah)
        parcel.writeInt(jumlah_penduduk)
        parcel.writeInt(jumlah_kecamatan)
        parcel.writeInt(jumlah_kelurahan)
        parcel.writeInt(jumlah_desa)
        parcel.writeString(url_peta_wilayah)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<KabKota> {
        override fun createFromParcel(parcel: Parcel): KabKota = KabKota(parcel)
        override fun newArray(size: Int): Array<KabKota?> = arrayOfNulls(size)
    }
}
