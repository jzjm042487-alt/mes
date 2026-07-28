
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "DGMOMGLLJJCKGLKCMX",
    nodeCode: "dgmomglljjckglkcmxs",
    allowEmpty: true
})
export class DGMOMGLLJJCKGLKCMXEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomExpectedReplenishment',
        dataField: 'momExpectedReplenishment',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomExpectedReplenishment',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momExpectedReplenishment: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomAvailableStock',
    })
    momAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOutBoundQuantity',
    })
    momOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPhysicallnventory',
    })
    momPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCollectibleQuantity',
    })
    momCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInspectionCode: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomPeriodValidity',
        enableTimeZone: true,
    })
    momPeriodValidity: string;

    @NgField({
        originalDataField: 'MOMWAREHOUSENAME',
        dataField: 'momwarehousename',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMWAREHOUSENAME',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momwarehousename: string;

    @NgField({
        originalDataField: 'MOMMATERIALNAME',
        dataField: 'mommaterialname',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMATERIALNAME',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommaterialname: string;

    @NgField({
        originalDataField: 'MOMMATERIALCODE',
        dataField: 'mommaterialcode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMATERIALCODE',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommaterialcode: string;

    @NgField({
        originalDataField: 'MOMSPECIFICATIONS',
        dataField: 'momspecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMSPECIFICATIONS',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momspecifications: string;

    @NgField({
        originalDataField: 'MOMMARK',
        dataField: 'mommark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMARK',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommark: string;

    @NgField({
        originalDataField: 'MOMUNIT',
        dataField: 'momunit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMUNIT',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momunit: string;

    @NgField({
        originalDataField: 'LOWERLIMITINVENTORY',
        dataField: 'lowerlimitinventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'LOWERLIMITINVENTORY',
    })
    lowerlimitinventory: any;

    @NgField({
        originalDataField: 'UPPERLIMITINVENTORY',
        dataField: 'upperlimitinventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'UPPERLIMITINVENTORY',
    })
    upperlimitinventory: any;

}