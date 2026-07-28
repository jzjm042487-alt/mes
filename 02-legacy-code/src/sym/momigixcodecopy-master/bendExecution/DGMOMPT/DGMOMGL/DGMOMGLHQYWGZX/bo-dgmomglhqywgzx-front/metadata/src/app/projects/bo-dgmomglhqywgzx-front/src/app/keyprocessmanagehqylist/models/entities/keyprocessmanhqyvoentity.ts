
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "KeyprocessmanhqyVo",
    nodeCode: "keyprocessmanhqyVos",
    allowEmpty: true
})
export class KeyprocessmanhqyVoEntity extends Entity {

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
        originalDataField: 'jobNumber',
        dataField: 'jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    jobNumber: string;

    @NgField({
        originalDataField: 'PartDrawNumber',
        dataField: 'partDrawNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartDrawNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    partDrawNumber: string;

    @NgField({
        originalDataField: 'CompDrawNumber',
        dataField: 'compDrawNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CompDrawNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    compDrawNumber: string;

    @NgField({
        originalDataField: 'ProcessNumber',
        dataField: 'processNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    processNumber: string;

    @NgField({
        originalDataField: 'WorkCenter',
        dataField: 'workCenter',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WorkCenter',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    workCenter: string;

    @NgField({
        originalDataField: 'Specifications',
        dataField: 'specifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Specifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    specifications: string;

    @NgField({
        originalDataField: 'Weight',
        dataField: 'weight',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Weight',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    weight: string;

    @NgField({
        originalDataField: 'MaterialQuality',
        dataField: 'materialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    materialQuality: string;

    @NgField({
        originalDataField: 'Len',
        dataField: 'len',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Len',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    len: string;

    @NgField({
        originalDataField: 'CuttingMaterials',
        dataField: 'cuttingMaterials',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CuttingMaterials',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    cuttingMaterials: string;

    @NgField({
        originalDataField: 'BevelingProcessing',
        dataField: 'bevelingProcessing',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BevelingProcessing',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    bevelingProcessing: string;

    @NgField({
        originalDataField: 'SplicingWelding',
        dataField: 'splicingWelding',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'SplicingWelding',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    splicingWelding: string;

    @NgField({
        originalDataField: 'DrawHoleLines',
        dataField: 'drawHoleLines',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DrawHoleLines',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    drawHoleLines: string;

    @NgField({
        originalDataField: 'DrillBorHoles',
        dataField: 'drillBorHoles',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DrillBorHoles',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    drillBorHoles: string;

    @NgField({
        originalDataField: 'CircumferentialWeld',
        dataField: 'circumferentialWeld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CircumferentialWeld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    circumferentialWeld: string;

    @NgField({
        originalDataField: 'InstallEarPlates',
        dataField: 'installEarPlates',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstallEarPlates',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    installEarPlates: string;

    @NgField({
        originalDataField: 'InstallLargePipes',
        dataField: 'installLargePipes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstallLargePipes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    installLargePipes: string;

    @NgField({
        originalDataField: 'InstallSmallPipes',
        dataField: 'installSmallPipes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstallSmallPipes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    installSmallPipes: string;

    @NgField({
        originalDataField: 'InstallAccessories',
        dataField: 'installAccessories',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstallAccessories',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    installAccessories: string;

    @NgField({
        originalDataField: 'InstallWaterPressureCover',
        dataField: 'installWaterPressureCover',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstallWaterPressureCover',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    installWaterPressureCover: string;

    @NgField({
        originalDataField: 'HeatTreatment',
        dataField: 'heatTreatment',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'HeatTreatment',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    heatTreatment: string;

    @NgField({
        originalDataField: 'WaterPressureTest',
        dataField: 'waterPressureTest',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WaterPressureTest',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    waterPressureTest: string;

    @NgField({
        originalDataField: 'DrawMarginLines',
        dataField: 'drawMarginLines',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DrawMarginLines',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    drawMarginLines: string;

}