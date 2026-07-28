
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomDeviceId",
    nodeCode: "momDeviceId"
})
export class DGMOMGLSYMXTSJSBTZ629cEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomDeviceId',
        dataField: 'momDeviceId',
        primary: true,
        initValue: '',
    })
    momDeviceId: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momDeviceId_ID',
        initValue: '',
    })
    momDeviceId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomEquipmentNumber',
        dataField: 'momDeviceId_MomEquipmentNumber',
        initValue: '',
    })
    momDeviceId_MomEquipmentNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'MomEquipmentName',
        dataField: 'momDeviceId_MomEquipmentName',
        initValue: '',
    })
    momDeviceId_MomEquipmentName: string;

}