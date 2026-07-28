
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3678pcsjwhAdministrativeInfo614fEntity } from './administrativeinfo614fentity';
import { Modalcontainer3678pcsjwhDGMOMGLHQYCZGLF64bEntity } from './dgmomglhqyczglf64bentity';

@NgEntity({
    originalCode: "DGMOMGLSYMPCJCSJWHMX",
    nodeCode: "dgmomglsympcjcsjwhmxs",
    allowEmpty: true
})
export class Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHMXEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomDiameterUpper',
        dataField: 'momDiameterUpper',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDiameterUpper',
    })
    momDiameterUpper: any;

    @NgField({
        originalDataField: 'MomDiameterLower',
        dataField: 'momDiameterLower',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDiameterLower',
    })
    momDiameterLower: any;

    @NgField({
        originalDataField: 'MomWallThicknessUpper',
        dataField: 'momWallThicknessUpper',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWallThicknessUpper',
    })
    momWallThicknessUpper: any;

    @NgField({
        originalDataField: 'MomWallThicknessLower',
        dataField: 'momWallThicknessLower',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWallThicknessLower',
    })
    momWallThicknessLower: any;

    @NgField({
        originalDataField: 'MomCorrectionFactor',
        dataField: 'momCorrectionFactor',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCorrectionFactor',
    })
    momCorrectionFactor: any;

    @NgField({
        originalDataField: 'MomMaterialMW',
        dataField: 'momMaterialMW',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialMW',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMaterialMW: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3678pcsjwhAdministrativeInfo614fEntity
    })
    momCreateEdit: Modalcontainer3678pcsjwhAdministrativeInfo614fEntity;
    @NgObject({
        dataField: 'momMaterial',
        originalDataField: 'MomMaterial',
        type: Modalcontainer3678pcsjwhDGMOMGLHQYCZGLF64bEntity
    })
    momMaterial: Modalcontainer3678pcsjwhDGMOMGLHQYCZGLF64bEntity;
}